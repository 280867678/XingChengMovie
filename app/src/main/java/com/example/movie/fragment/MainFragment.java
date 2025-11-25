package com.example.movie.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;

import com.alibaba.fastjson.JSON;
import com.example.movie.R;
import com.example.movie.activity.SearchActivity;
import com.example.movie.adapter.MyViewPagerAdapter;
import com.example.movie.bean.iqiyi.tabtag.Data;

import com.example.movie.bean.iqiyi.tabtag.IQiYiTabTag;
import com.example.movie.common.BaseFragment;
import com.example.movie.utils.DpxUtil;
import com.example.movie.utils.SourceList;
import com.google.android.material.tabs.TabLayout;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;


public class MainFragment extends BaseFragment implements TabLayout.OnTabSelectedListener, ViewSwitcher.ViewFactory {

    @BindView(R.id.llyt_line)
    public LinearLayout llytLine;
    @BindView(R.id.rlyt_top_bar)
    public RelativeLayout rlytTopBar;
    @BindView(R.id.tablayout)
    public TabLayout mTabLayout;
    @BindView(R.id.tv_line)
    public TextView tvLine;
    @BindView(R.id.viewpager)
    public ViewPager mViewPager;



    private List<BaseFragment> fragmentList = new ArrayList<>();
    public List<Data> listTab = new ArrayList<>();
    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    if (listTab.size()==0) {
                        Data yiTab = new Data();
                        yiTab.setChannemName("获取数据失败");
                        listTab.add(yiTab);
                    }
                    initFragments();
                    initTabLayout();
                    break;

                case 11:
                    initTabLayout();
                    break;

                default:
                    break;
            }
            return false;
        }
    });

    public MainFragment() {

    }


    public static MainFragment newInstance(String param1, String param2) {
        MainFragment fragment = new MainFragment();
//        Bundle args = new Bundle();
//        args.putString(ARG_PARAM1, param1);
//        args.putString(ARG_PARAM2, param2);
//        fragment.setArguments(args);
        return fragment;
    }

    @OnClick({R.id.llyt_cast, R.id.iv_action_search, R.id.iv_action_down, R.id.iv_action_collect, R.id.iv_action_history})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.llyt_cast) {

            return;
        }
        switch (id) {
            case R.id.iv_action_collect /* 2131362139 */:

                return;
            case R.id.iv_action_down /* 2131362140 */:

                return;
            case R.id.iv_action_history /* 2131362141 */:

                return;
            case R.id.iv_action_search /* 2131362142 */:
                startActivity(new Intent(baseActivity, SearchActivity.class));
                return;
            default:
                return;
        }
    }

    /**
     * 加载页面布局文件
     *
     * @return 布局ID
     */
    @Override
    protected int setContentView() {
        return R.layout.fragment_main;
    }


    private static int getStatusBarHeight(Context context) {
        // 获得状态栏高度
        int resourceId = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return context.getResources().getDimensionPixelSize(resourceId);
    }
    int checkedItem = 0; //默认选中的item
    /**
     * 让布局中的view与fragment中的变量建立起映射
     */
    @Override
    protected void init() {

        llytLine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SourceList sourceList = new SourceList();
                SharedPreferences sharedPreferences= baseActivity.getSharedPreferences("data", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                for (int i=0;i<sourceList.getApiList().size();i++) {
                    String jx=sharedPreferences.getString("jx","");
                    if(sourceList.getApiList().get(i).equals(jx)){
                        checkedItem=i;
                    }
                }


                AlertDialog.Builder builder = new AlertDialog.Builder(baseActivity);
                builder.setTitle("切换源：");

                String[] cities = sourceList.getApiList().toArray(new String[0]);

                builder.setSingleChoiceItems(cities, checkedItem, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        checkedItem = which;
                    }
                });
                //设置正面按钮
                String[] finalCities = cities;
                builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {


                        editor.putString("jx", sourceList.getApiList().get(checkedItem));
                        editor.commit();//或者editor.apply();
                        dialog.dismiss();


                    }
                });
                //设置反面按钮
                builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });
        this.rlytTopBar.getLayoutParams().height = getStatusBarHeight(baseActivity) + DpxUtil.dpx(45);
        this.rlytTopBar.setPadding(0, getStatusBarHeight(baseActivity), 0, 0);


        initTab();
    }

    private void initTab() {
        OkGo.<String>get("https://mesh.if.iqiyi.com/portal/videolib/pcw/tag?version=1.0&device=f63b6777f4f230461fd43e0190403c0e&uid=").execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                if (!response.body().isEmpty() && response.body() != null) {
                    IQiYiTabTag iQiYi = JSON.parseObject(response.body(), IQiYiTabTag.class);
                    List<Data> list = iQiYi.getData();
                    for (Data item : list) {
                        listTab.add(item);
                    }
                }
                handler.sendEmptyMessageDelayed(0, 100);

            }
        });
    }

    private void initTabLayout() {
        if (!isAdded()) {
            handler.sendEmptyMessageDelayed(11, 1000);
            return;
        }
        this.mTabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
        MyViewPagerAdapter adapter = new MyViewPagerAdapter(getChildFragmentManager(), fragmentList);
        this.mViewPager.setAdapter(adapter);
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(this.mTabLayout));
        this.mTabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new TabLayout.ViewPagerOnTabSelectedListener(this.mViewPager));
        int size = this.listTab.size();
        int i = 0;
        while (i < size) {
            TabLayout tabLayout = this.mTabLayout;
            tabLayout.addTab(tabLayout.newTab().setCustomView(getTabView(i)), i, i == 0);
            i++;
        }
    }

    private void initFragments() {
        this.fragmentList.clear();
//        this.fragmentList.add(new RecommendFragment());
//        int size = this.categoryList.size();
//        for (int i = 1; i < size; i++) {
//            MovieFragment allMovieFragment = new MovieFragment();
//            Bundle bundle = new Bundle();
//            bundle.putString("link", this.categoryList.get(i).getId());
//            allMovieFragment.setArguments(bundle);
//            this.fragmentList.add(allMovieFragment);
//        }
        for (int i = 0; i < this.listTab.size(); i++) {
            FirstFragment allMovieFragment =FirstFragment.newInstance(listTab.get(i));
//            Bundle bundle = new Bundle();
//            bundle.putString("link", this.listTab.get(i).getUrl());
//            bundle.putSerializable("tag", (Serializable)this.listTab.get(i).getTags());
//            allMovieFragment.setArguments(bundle);
            this.fragmentList.add(allMovieFragment);
        }
    }


    private View getTabView(int i) {
//        FragmentActivity activity = getActivity();
//        if (activity == null) {
//            return null;
//        }
//        View inflate = LayoutInflater.from(activity).inflate(R.layout.layout_tab, (ViewGroup) null);
//        ((TextView) inflate.findViewById(R.id.tab_item_textview)).setText(this.strings[i]);
//        return inflate;
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        View view = LayoutInflater.from(activity).inflate(R.layout.layout_tab, null);
        TextView textView = view.findViewById(R.id.tab_item_textview);
        textView.setText(this.listTab.get(i).getChannemName());
        return view;
    }

    /**
     * 加载要显示的数据
     */
    @Override
    protected void lazyLoad() {

    }

    @Override
    public View makeView() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        TextView tv = new TextView(activity);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
        tv.setTextColor(ContextCompat.getColor(activity, R.color.color_99));
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER_VERTICAL
        );
        params.leftMargin = DpxUtil.dp2px(activity, 16);
        tv.setLayoutParams(params);
        return tv;
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        //设置选中状态下tab字体显示样式
        View view = tab.getCustomView();
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(22);
            Activity activity = getActivity();
            if (activity == null) {
                return;
            }
            ((TextView) view).setTextColor(ContextCompat.getColor(activity, R.color.colorPrimaryDark));
        }
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {
        View customView = tab.getCustomView();
        if (customView instanceof TextView) {
            TextView textView = (TextView) customView;
            textView.setTextSize(15);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                textView.setTextColor(ContextCompat.getColor(activity, R.color.color_66));
            }
        }
    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }
}