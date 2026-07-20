package com.xgd.man;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.bumptech.glide.Glide;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class SwaplistActivity extends AppCompatActivity {


    private SwipeRefreshLayout swipeRefresh;
    private RecyclerView recyclerView;
    private SwaplistAdapter adapter;


    private int Start = 0;
    private int pageSize = 5;
    private boolean isLoading = false;
    private boolean isAllLoaded = false;
    private int totalCount = 0;


    private List<Integer> availableCidList = new ArrayList<>();
    private int currentCidIndex = 0;
    private int currentCid = 36;
    private boolean isFetchingCid = false;


    private List<WallpaperItem> allDataList = new ArrayList<>();


    private RelativeLayout previewLayout;
    private PhotoView photoView;
    private ImageButton btnClosePreview;


    public static class WallpaperItem {
        private String id;
        private String img_1600_900;
        private String resolution;
        private String tag;
        private String class_id;

        public String getImageUrl() {
            return img_1600_900;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_swaplist);

        initViews();
        setupSwipeRefresh();
        setupScrollListener();
        fetchAvailableCidList();
    }

    private void initViews() {//初始化
        swipeRefresh = findViewById(R.id.swipeRefresh);
        recyclerView = findViewById(R.id.recyclerView);
        previewLayout = findViewById(R.id.previewLayout);
        photoView = findViewById(R.id.photoView);
        btnClosePreview = findViewById(R.id.btnClosePreview);


        btnClosePreview.setOnClickListener(v -> closePreview());
        previewLayout.setOnClickListener(v -> closePreview());

        //recyclerView.setLayoutManager(new LinearLayoutManager(this));
        //adapter = new SwaplistAdapter(this);  // 传入 Activity
        //recyclerView.setAdapter(adapter);
    }

    private void closePreview() {//关闭放大页面
        previewLayout.setVisibility(View.GONE);
        photoView.setImageBitmap(null);
    }

    public void showImagePreview(String imageUrl) {
        Glide.with(this)
                .load(imageUrl)
                .into(photoView);
        previewLayout.setVisibility(View.VISIBLE);
    }


    private void fetchAvailableCidList() {
        if (isFetchingCid) return;
        isFetchingCid = true;
        availableCidList.clear();
        Toast.makeText(this, "正在获取分类列表...", Toast.LENGTH_SHORT).show();
        testSingleCid(1);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SwaplistAdapter(this);  // 传入 Activity
        recyclerView.setAdapter(adapter);
    }

    private void testSingleCid(int cid) {
        String url = "http://cdn.apc.360.cn/index.php?c=WallPaper&a=getAppsByCategory" +
                "&from=360chrome&cid=" + cid + "&start=0&count=1";
        Log.d("lifecycle","activity:testSingCid");

        new Thread(() -> {
            try {
                OkHttpClient client = new OkHttpClient.Builder()
                        .connectTimeout(5, java.util.concurrent.TimeUnit.SECONDS)
                        .readTimeout(5, java.util.concurrent.TimeUnit.SECONDS)
                        .build();

                Request request = new Request.Builder().url(url).build();
                Response response = client.newCall(request).execute();

                if (response.isSuccessful()) {
                    String json = response.body().string();
                    Gson gson = new Gson();
                    JsonObject obj = gson.fromJson(json, JsonObject.class);
                    String errno = obj.get("errno").getAsString();
                    if ("0".equals(errno)) {
                        availableCidList.add(cid);
                    }
                }

                int nextCid = cid + 1;
                if (nextCid <= 36) {
                    testSingleCid(nextCid);
                } else {
                    runOnUiThread(() -> {
                        isFetchingCid = false;
                        swipeRefresh.setRefreshing(false);
                        Toast.makeText(SwaplistActivity.this,
                                "找到 " + availableCidList.size() + " 个分类", Toast.LENGTH_SHORT).show();

                        if (availableCidList.isEmpty()) {
                            availableCidList.add(36);
                        }
                        currentCidIndex = 0;
                        currentCid = availableCidList.get(currentCidIndex);
                        Start = 0;
                        isAllLoaded = false;
                        loadData(false);
                    });
                }
            } catch (IOException e) {
                int nextCid = cid + 1;
                if (nextCid <= 36) {
                    testSingleCid(nextCid);
                } else {
                    runOnUiThread(() -> {
                        isFetchingCid = false;
                        swipeRefresh.setRefreshing(false);
                        if (availableCidList.isEmpty()) {
                            availableCidList.add(36);
                        }
                        currentCid = availableCidList.get(0);
                        loadData(false);
                    });
                }
            }
        }).start();
    }
    private void setupSwipeRefresh() {
        swipeRefresh.setColorSchemeResources(
                android.R.color.holo_red_light,
                android.R.color.holo_blue_light,
                android.R.color.holo_green_light
        );

        swipeRefresh.setOnRefreshListener(() -> {
            if (availableCidList.isEmpty()) {
                swipeRefresh.setRefreshing(false);
                Toast.makeText(this, "稍微等一下", Toast.LENGTH_SHORT).show();
                return;
            }

            currentCidIndex++;
            if (currentCidIndex >= availableCidList.size()) {
                currentCidIndex = 0;
            }
            currentCid = availableCidList.get(currentCidIndex);

            Start = 0;
            isAllLoaded = false;
            allDataList.clear();
            adapter.setData(allDataList);
            loadData(false);
        });
    }


    private void setupScrollListener() {
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView rv, int dx, int dy) {
                Log.d("lifecycle","activity:setScrollListener");
                super.onScrolled(rv, dx, dy);
                if (dy > 0) {
                    LinearLayoutManager lm = (LinearLayoutManager) rv.getLayoutManager();
                    int total = adapter.getItemCount();
                    int lastVisible = lm.findLastVisibleItemPosition();
                    if (!isLoading && !isAllLoaded && total > 0 && lastVisible >= total - 2) {
                        loadData(true);
                    }
                }
            }
        });
    }


    private void loadData(boolean isLoadMore) {
        if (isLoading) return;
        if (isLoadMore && isAllLoaded) {
            Toast.makeText(this, "当前分类已到底", Toast.LENGTH_SHORT).show();
            return;
        }

        isLoading = true;
        if (!isLoadMore) {
            swipeRefresh.setRefreshing(true);
        }

        String url = "http://cdn.apc.360.cn/index.php?c=WallPaper&a=getAppsByCategory" +
                "&from=360chrome&cid=" + currentCid + "&start=" + Start + "&count=" + pageSize;

        new Thread(() -> {
            try {
                OkHttpClient client = new OkHttpClient.Builder()
                        .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                        .readTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
                        .build();

                Request request = new Request.Builder().url(url).build();
                Response response = client.newCall(request).execute();

                if (!response.isSuccessful()) {
                    handleError(isLoadMore);
                    return;
                }

                String json = response.body().string();
                Gson gson = new Gson();
                JsonObject obj = gson.fromJson(json, JsonObject.class);

                String errno = obj.get("errno").getAsString();
                if (!"0".equals(errno)) {
                    handleError(isLoadMore);
                    return;
                }

                totalCount = obj.get("total").getAsInt();
                Type listType = new TypeToken<List<WallpaperItem>>() {}.getType();
                List<WallpaperItem> newList = gson.fromJson(obj.get("data"), listType);

                runOnUiThread(() -> {
                    if (!isLoadMore) {
                        allDataList = newList;
                    } else {
                        if (newList != null && !newList.isEmpty()) {
                            allDataList.addAll(newList);
                        }
                    }

                    adapter.setData(allDataList);
                    if (allDataList.size() >= totalCount) {
                        isAllLoaded = true;
                    }

                    Start += pageSize;
                    isLoading = false;
                    swipeRefresh.setRefreshing(false);

                    if (newList == null || newList.isEmpty()) {
                        Toast.makeText(SwaplistActivity.this, "没有更多图片了", Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (IOException e) {
                Log.e("SwaplistActivity", "网络错误", e);
                handleError(isLoadMore);
            } catch (Exception e) {
                Log.e("SwaplistActivity", "解析错误", e);
                handleError(isLoadMore);
            }
        }).start();
    }

    private void handleError(boolean isLoadMore) {
        runOnUiThread(() -> {
            isLoading = false;
            swipeRefresh.setRefreshing(false);
            Toast.makeText(SwaplistActivity.this, "加载失败，请重试", Toast.LENGTH_SHORT).show();
        });
    }
}