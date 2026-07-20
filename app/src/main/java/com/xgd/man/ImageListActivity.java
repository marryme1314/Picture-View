package com.xgd.man;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ImageListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ImageListAdapter adapter;
    private List<ImageItem> imageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_list);

        initData();

        recyclerView = findViewById(R.id.recyclerView);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);

        recyclerView.setLayoutManager(layoutManager);

        adapter = new ImageListAdapter(this, imageList);//把图片数据传进去
        recyclerView.setAdapter(adapter);//recyclerView开始
    }

    private void initData() {
        imageList.add(new ImageItem("https://picsum.photos/id/1015/800/400", "自然风光"));
        imageList.add(new ImageItem("https://picsum.photos/id/101/800/400", "骑行者的天堂"));
        imageList.add(new ImageItem("https://picsum.photos/id/102/800/400", "让人垂涎欲滴"));
        imageList.add(new ImageItem("https://picsum.photos/id/103/800/400", "清澈见底"));
        imageList.add(new ImageItem("https://picsum.photos/id/104/800/400", "忠诚的朋友"));
        imageList.add(new ImageItem("https://picsum.photos/id/106/800/400", "芬芳四溢"));
        imageList.add(new ImageItem("https://picsum.photos/id/107/800/400", "一望无际"));
        imageList.add(new ImageItem("https://picsum.photos/id/108/800/400", "历史的痕迹"));
        imageList.add(new ImageItem("https://picsum.photos/id/109/800/400", "波涛汹涌"));
        imageList.add(new ImageItem("https://picsum.photos/id/110/800/400", "空气清新"));
    }


    public static class ImageItem {
        private String imageUrl;
        private String description;

        public ImageItem(String imageUrl, String description) {
            this.imageUrl = imageUrl;
            this.description = description;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public String getDescription() {
            return description;
        }
    }
}