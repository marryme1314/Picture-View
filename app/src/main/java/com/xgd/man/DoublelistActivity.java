package com.xgd.man;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DoublelistActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DoublelistAdapter adapter;
    private List<imageItem> imageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doublelist);
        initData();
        recyclerView = findViewById(R.id.recyclerView);
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);//Grid设置双列
        recyclerView.setLayoutManager(layoutManager);
        adapter = new DoublelistAdapter(this, imageList);
        recyclerView.setAdapter(adapter);
        Log.d("Lifecycle","activity:onCreate");
    }

    private void initData() {
        imageList.add(new imageItem("https://picsum.photos/id/1015/800/400", "大海"));
        imageList.add(new imageItem("https://picsum.photos/id/101/800/400", "好大的房子"));
        imageList.add(new imageItem("https://picsum.photos/id/102/800/400", "好吃的"));
        imageList.add(new imageItem("https://picsum.photos/id/103/800/400", "躺在草坪"));
        imageList.add(new imageItem("https://picsum.photos/id/104/800/400", "叶工要一起打篮球吗"));
        imageList.add(new imageItem("https://picsum.photos/id/106/800/400", "好看的花"));
        imageList.add(new imageItem("https://picsum.photos/id/107/800/400", "好绿的草"));
        imageList.add(new imageItem("https://picsum.photos/id/108/800/400", "这好像是椰子树"));
        imageList.add(new imageItem("https://picsum.photos/id/109/800/400", "早上的阳光"));
        imageList.add(new imageItem("https://picsum.photos/id/110/800/400", "人生是旷野啊孩子"));
    }

    public static class imageItem {
        private String imageUrl;
        private String description;

        public imageItem(String imageUrl, String description) {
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
