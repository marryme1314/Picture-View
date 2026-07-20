package com.xgd.man;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;

public class MyActivity extends AppCompatActivity {
    private ViewPager viewPager;
    private LinearLayout dotLayout;
    private TextView tvBannerTitle;

    private int[] images = {
            R.drawable.d1, R.drawable.d2, R.drawable.d3,
            R.drawable.d4, R.drawable.d5, R.drawable.d6
    };

    private String[] titles = {
            "天蓬元帅",
            "川藏线",
            "好吃的",
            "英文",
            "鲜花",
            "曼巴out!"
    };

    private List<ImageView> dotList = new ArrayList<>();
    private Handler handler = new Handler();
    private int currentItem = 0;
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wangluo);

        viewPager = findViewById(R.id.viewPager);
        dotLayout = findViewById(R.id.dotLayout);
        tvBannerTitle = findViewById(R.id.tvBannerTitle);

        tvBannerTitle.setText(titles[0]);

        MyAdapter adapter = new MyAdapter(this, images);
        viewPager.setAdapter(adapter);
        initDots();

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float offset, int offsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                updateDots(position);
                fadeTitle(position);
                currentItem = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        startAutoScroll();

        viewPager.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    stopAutoScroll();
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    startAutoScroll();
                    break;
            }
            return false;
        });
    }

    private void fadeTitle(int position) {

        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(tvBannerTitle, "alpha", 1f, 0f);//alpha透明度
        fadeOut.setDuration(200);
        fadeOut.start();

        handler.postDelayed(() -> {
            tvBannerTitle.setText(titles[position]);
            ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tvBannerTitle, "alpha", 0f, 1f);
            fadeIn.setDuration(200);
            fadeIn.start();
        }, 200);
    }

    private void initDots() {
        dotList.clear();
        dotLayout.removeAllViews();
        for (int i = 0; i < images.length; i++) {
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
            dotList.get(i).setImageResource(
                    i == position ? R.drawable.white : R.drawable.grey);
        }
    }

    private void startAutoScroll() {
        stopAutoScroll();
        if (runnable == null) {
            runnable = () -> {
                currentItem = (currentItem + 1) % images.length;
                viewPager.setCurrentItem(currentItem, true);
                handler.postDelayed(runnable, 3000);
            };
        }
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