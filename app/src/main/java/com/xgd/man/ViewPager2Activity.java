package com.xgd.man;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class ViewPager2Activity extends AppCompatActivity {

    private ViewPager2 viewPager2;
    private LinearLayout dotLayout;
    private TextView tvTitle;

    private List<String> imageUrls = new ArrayList<>();
    private String[] titles = {"风景", "川藏线", "美食诱惑", "英文", "花", "曼巴out!"};

    private List<ImageView> dotList = new ArrayList<>();
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewpager2);

        initData();
        initView();
        initListener();
        startAutoScroll();
    }


    private void initData() {
        imageUrls.add("https://picsum.photos/id/1015/800/400");
        imageUrls.add("https://picsum.photos/id/101/800/400");
        imageUrls.add("https://picsum.photos/id/102/800/400");
        imageUrls.add("https://picsum.photos/id/103/800/400");
        imageUrls.add("https://picsum.photos/id/104/800/400");
        imageUrls.add("https://picsum.photos/id/106/800/400");
    }


    private void initView() {
        viewPager2 = findViewById(R.id.viewPager2);
        dotLayout = findViewById(R.id.dotLayout);
        tvTitle = findViewById(R.id.tvTitle);


        tvTitle.setText(titles[0]);


        ViewPager2Adapter adapter = new ViewPager2Adapter(this, imageUrls);
        viewPager2.setAdapter(adapter);


        initDots();
    }

    private void initListener() {
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateDots(position);
                fadeTitle(position);
            }
        });
    }


    private void initDots() {
        dotList.clear();
        dotLayout.removeAllViews();

        for (int i = 0; i < imageUrls.size(); i++) {
            ImageView dot = new ImageView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(16, 16);
            params.setMargins(8, 0, 8, 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.grey : R.drawable.white);
            dotList.add(dot);
            dotLayout.addView(dot);
        }
    }


    private void updateDots(int position) {
        for (int i = 0; i < dotList.size(); i++) {
            dotList.get(i).setImageResource(i == position ? R.drawable.white : R.drawable.grey);
        }
    }


    private void fadeTitle(int position) {

        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(tvTitle, "alpha", 1f, 0f);
        fadeOut.setDuration(200);
        fadeOut.start();


        handler.postDelayed(() -> {
            tvTitle.setText(titles[position]);
            ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tvTitle, "alpha", 0f, 1f);
            fadeIn.setDuration(200);
            fadeIn.start();
        }, 200);
    }


    private void startAutoScroll() {
        stopAutoScroll();
        runnable = () -> {
            int currentItem = viewPager2.getCurrentItem();
            int nextItem = (currentItem + 1) % imageUrls.size();
            viewPager2.setCurrentItem(nextItem, true);
            handler.postDelayed(runnable, 3000);
        };
        handler.postDelayed(runnable, 3000);
    }


    private void stopAutoScroll() {
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAutoScroll();
    }
}