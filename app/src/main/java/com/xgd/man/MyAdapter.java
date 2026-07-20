package com.xgd.man;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.viewpager.widget.PagerAdapter;

public class MyAdapter extends PagerAdapter {
    private Context context;
    private int[] images;

    public MyAdapter(Context context, int[] images) {
        this.context = context;
        this.images = images;
    }

    //view容器，adapter桥梁
    @Override
    public int getCount() {
        return images.length;
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(images[position]);//获取图片id
        container.addView(imageView);//传进去
        Log.d("Myadapter", "instantiateItem" + position);
        return imageView;
    }

    //移除回收页面
    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
        Log.d("Myadapter", "destroyItem" + position);
    }
}
//程序崩溃问题
//fest.xml没有注册
//TItle每一张图片对应一个名称，在图片上面上面有个文字浮现
//viewpager2创建轮播图