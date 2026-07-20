package com.xgd.man;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ConfigFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_config, container, false);

        Button xianxin = view.findViewById(R.id.Xianxin);
        xianxin.setOnClickListener(v -> startActivity(new Intent(getActivity(), XianxinActivity.class)));

        Button xiangdui = view.findViewById(R.id.Xiangdui);
        xiangdui.setOnClickListener(v -> startActivity(new Intent(getActivity(), XiangduiActivity.class)));

        Button btnViewPager2 = view.findViewById(R.id.btnViewPager2);
        btnViewPager2.setOnClickListener(v -> startActivity(new Intent(getActivity(), ViewPager2Activity.class)));

        Button btnImageList = view.findViewById(R.id.btnImageList);
        btnImageList.setOnClickListener(v -> startActivity(new Intent(getActivity(), ImageListActivity.class)));

        Button btnDoublelist = view.findViewById(R.id.btnDoublelist);
        btnDoublelist.setOnClickListener(v -> startActivity(new Intent(getActivity(), DoublelistActivity.class)));

        Button btnSwaplist = view.findViewById(R.id.btnSwaplist);
        btnSwaplist.setOnClickListener(v -> startActivity(new Intent(getActivity(), SwaplistActivity.class)));
        Button btnLocalBanner = view.findViewById(R.id.btnLocalBanner);
        btnLocalBanner.setOnClickListener(v -> startActivity(new Intent(getActivity(), MyActivity.class)));

        Button btnNetworkBanner = view.findViewById(R.id.btnNetworkBanner);
        btnNetworkBanner.setOnClickListener(v -> startActivity(new Intent(getActivity(), WangluoActivity.class)));
        Log.d("lifecycle","Fragment:onCreateView");
        return view;
    }
}