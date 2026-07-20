package com.xgd.man;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("lifecycle", "Activity: onCreate");

        viewPager = findViewById(R.id.viewPager);
        bottomNav = findViewById(R.id.bottomNav);

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(4);
        viewPager.setUserInputEnabled(false);

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                viewPager.setCurrentItem(0);
                return true;
            } else if (itemId == R.id.navigation_picture) {
                viewPager.setCurrentItem(1);
                return true;
            } else if (itemId == R.id.navigation_config) {
                viewPager.setCurrentItem(2);
                return true;
            } else if (itemId == R.id.navigation_my) {
                viewPager.setCurrentItem(3);
                return true;
            }
            return false;
        });

        bottomNav.setSelectedItemId(R.id.navigation_home);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("lifecycle", "Activity: onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("lifecycle", "Activity: onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("lifecycle", "Activity: onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("lifecycle", "Activity: onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("lifecycle", "Activity: onDestroy");
    }
}//ACTIVITY,fragment生命周期