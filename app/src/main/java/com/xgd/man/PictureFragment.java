package com.xgd.man;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.List;

public class PictureFragment extends Fragment {

    private ViewPager viewPager;
    private LinearLayout dotLayout;
    private TextView tvBannerTitle;

    private final List<String> imageUrls = new ArrayList<>();
    private final String[] titles = {"巴啦啦", "能量", "古塔那", "黑魔仙", "全身变", "bone!"};

    private final List<ImageView> dotList = new ArrayList<>();
    private final Handler handler = new Handler();
    private int currentItem = 0;
    private Runnable runnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_picture, container, false);
        initImageUrls();
        viewPager = view.findViewById(R.id.viewPager);
        dotLayout = view.findViewById(R.id.dotLayout);
        tvBannerTitle = view.findViewById(R.id.tvBannerTitle);

        tvBannerTitle.setText(titles[0]);

        WangluoAdapter adapter = new WangluoAdapter(getContext(), imageUrls);
        viewPager.setAdapter(adapter);
        initDots();

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float offset, int offsetPixels) {}

            @Override
            public void onPageSelected(int position) {
                updateDots(position);
                fadeTitle(position);
                currentItem = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {}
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

        return view;
    }

    private void initImageUrls() {
        imageUrls.add("https://picsum.photos/id/1015/800/400");
        imageUrls.add("https://picsum.photos/id/101/800/400");
        imageUrls.add("https://picsum.photos/id/102/800/400");
        imageUrls.add("https://picsum.photos/id/103/800/400");
        imageUrls.add("https://picsum.photos/id/104/800/400");
        imageUrls.add("https://picsum.photos/id/106/800/400");
    }

    private void initDots() {
        dotList.clear();
        dotLayout.removeAllViews();
        for (int i = 0; i < imageUrls.size(); i++) {
            ImageView dot = new ImageView(getContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(16, 16);
            params.setMargins(8, 0, 8, 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.white : R.drawable.grey);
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
        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(tvBannerTitle, "alpha", 1f, 0f);
        fadeOut.setDuration(200);
        fadeOut.start();
        handler.postDelayed(() -> {
            tvBannerTitle.setText(titles[position]);
            ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tvBannerTitle, "alpha", 0f, 1f);
            fadeIn.setDuration(200);
            fadeIn.start();
        }, 200);
    }

    private void startAutoScroll() {
        stopAutoScroll();
        runnable = () -> {
            currentItem = (currentItem + 1) % imageUrls.size();
            viewPager.setCurrentItem(currentItem, true);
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
    public void onDestroyView() {
        super.onDestroyView();
        stopAutoScroll();
    }
}