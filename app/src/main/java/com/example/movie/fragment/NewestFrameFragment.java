package com.example.movie.fragment;

import android.app.Activity;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;

import com.example.movie.R;
import com.example.movie.adapter.MyViewPagerAdapter;
import com.example.movie.bean.iqiyi.tabtag.Data;
import com.example.movie.common.BaseFragment;
import com.example.movie.utils.DpxUtil;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


public class NewestFrameFragment extends BaseFragment implements TabLayout.OnTabSelectedListener, ViewSwitcher.ViewFactory  {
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
    public List<String> listTab = new ArrayList<>();



    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
//                    if (listTab.size()==0) {
//                        Data yiTab = new Data();
//                        yiTab.setChannemName("获取数据失败");
//                        listTab.add(yiTab);
//                    }
//                    initFragments();
//                    initTabLayout();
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

    public NewestFrameFragment() {
    }

    public static NewestFrameFragment newInstance(String param1, String param2) {
        NewestFrameFragment fragment = new NewestFrameFragment();
//        Bundle args = new Bundle();
//        args.putString(ARG_PARAM1, param1);
//        args.putString(ARG_PARAM2, param2);
//        fragment.setArguments(args);
        return fragment;
    }

    /**
     * 加载页面布局文件
     *
     * @return 布局ID
     */
    @Override
    protected int setContentView() {
        return R.layout.fragment_newest_frame;
    }

    /**
     * 让布局中的view与fragment中的变量建立起映射
     */
    @Override
    protected void init() {

        listTab.add("电影");
        listTab.add("电视机");
        listTab.add("综艺");
        listTab.add("动漫");
        listTab.add("儿童");
        listTab.add("经典");
        initFragments();
        initTabLayout();
    }

    private void initFragments() {
        this.fragmentList.clear();
        for (int i = 0; i < this.listTab.size(); i++) {
            NumberKanFragment allMovieFragment =NumberKanFragment.newInstance(listTab.get(i),(i+1));
            this.fragmentList.add(allMovieFragment);
        }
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
    private View getTabView(int i) {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        View view = LayoutInflater.from(activity).inflate(R.layout.layout_tab, null);
        TextView textView = view.findViewById(R.id.tab_item_textview);
        textView.setText(this.listTab.get(i));
        return view;
    }

    /**
     * 加载要显示的数据
     */
    @Override
    protected void lazyLoad() {
        Toast.makeText(baseActivity, "NewestFrameFragment", Toast.LENGTH_SHORT).show();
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