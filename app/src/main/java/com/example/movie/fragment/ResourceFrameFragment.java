package com.example.movie.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.example.movie.R;
import com.example.movie.adapter.HomeHotVodAdapter;
import com.example.movie.bean.tvbox.Movie;
import com.example.movie.common.BaseFragment;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.AbsCallback;
import com.lzy.okgo.model.Response;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class ResourceFrameFragment extends BaseFragment {
    private LinearLayout tvLive;
    private LinearLayout tvSearch;
    private LinearLayout tvSetting;
    private LinearLayout tvHistory;
    private LinearLayout tvCollect;
    private LinearLayout tvPush;
    private HomeHotVodAdapter homeHotVodAdapter;
    private List<Movie.Video> homeSourceRec;
    public ResourceFrameFragment() {
    }

    public static ResourceFrameFragment newInstance(String param1, String param2) {
        ResourceFrameFragment fragment = new ResourceFrameFragment();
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
        return R.layout.fragment_resource_frame;
    }

    /**
     * 让布局中的view与fragment中的变量建立起映射
     */
    @Override
    protected void init() {
        tvLive = rootView.findViewById(R.id.tvLive);
        tvSearch = rootView.findViewById(R.id.tvSearch);
        tvSetting = rootView.findViewById(R.id.tvSetting);
        tvCollect = rootView.findViewById(R.id.tvFavorite);
        tvHistory = rootView.findViewById(R.id.tvHistory);
        tvPush = rootView.findViewById(R.id.tvPush);
//        tvLive.setOnClickListener(this);
//        tvSearch.setOnClickListener(this);
//        tvSetting.setOnClickListener(this);
//        tvHistory.setOnClickListener(this);
//        tvPush.setOnClickListener(this);
//        tvCollect.setOnClickListener(this);
//        tvLive.setOnFocusChangeListener(focusChangeListener);
//        tvSearch.setOnFocusChangeListener(focusChangeListener);
//        tvSetting.setOnFocusChangeListener(focusChangeListener);
//        tvHistory.setOnFocusChangeListener(focusChangeListener);
//        tvPush.setOnFocusChangeListener(focusChangeListener);
//        tvCollect.setOnFocusChangeListener(focusChangeListener);
        RecyclerView tvHotList = rootView.findViewById(R.id.tvHotList);
        homeHotVodAdapter = new HomeHotVodAdapter();
//        homeHotVodAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
//            @Override
//            public void onItemClick(BaseQuickAdapter adapter, View view, int position) {
//                if (ApiConfig.get().getSourceBeanList().isEmpty())
//                    return;
//                Movie.Video vod = ((Movie.Video) adapter.getItem(position));
//                if (vod.id != null && !vod.id.isEmpty()) {
//                    Bundle bundle = new Bundle();
//                    bundle.putString("id", vod.id);
//                    bundle.putString("sourceKey", vod.sourceKey);
//                    jumpActivity(DetailActivity.class, bundle);
//                } else {
//                    Intent newIntent = new Intent(mContext, SearchActivity.class);
//                    newIntent.putExtra("title", vod.name);
//                    newIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                    mActivity.startActivity(newIntent);
//                }
//            }
//        });

        tvHotList.setLayoutManager(new GridLayoutManager(baseActivity,3));
        tvHotList.setAdapter(homeHotVodAdapter);

    }

    private void initHomeHotVod(HomeHotVodAdapter homeHotVodAdapter) {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        int day = cal.get(Calendar.DATE);
        String today = String.format("%d%d%d", year, month, day);
        OkGo.<String>get("https://movie.douban.com/j/new_search_subjects?sort=U&range=0,10&tags=&playable=1&start=0&year_range=" + year + "," + year).execute(new AbsCallback<String>() {
            @Override
            public void onSuccess(Response<String> response) {
                String netJson = response.body();
//                Hawk.put("home_hot_day", today);
//                Hawk.put("home_hot", netJson);
                baseActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        homeHotVodAdapter.setDiffNewData(loadHots(netJson));
                        homeHotVodAdapter.notifyDataSetChanged();
                    }
                });
            }

            @Override
            public String convertResponse(okhttp3.Response response) throws Throwable {
                return response.body().string();
            }
        });

    }

    private ArrayList<Movie.Video> loadHots(String json) {
        ArrayList<Movie.Video> result = new ArrayList<>();
        try {
            JsonObject infoJson = new Gson().fromJson(json, JsonObject.class);
            JsonArray array = infoJson.getAsJsonArray("data");
            for (JsonElement ele : array) {
                JsonObject obj = (JsonObject) ele;
                Movie.Video vod = new Movie.Video();
                vod.name = obj.get("title").getAsString();
                vod.note = obj.get("rate").getAsString();
                vod.pic = obj.get("cover").getAsString();
                result.add(vod);
            }
        } catch (Throwable th) {

        }
        return result;
    }

    /**
     * 加载要显示的数据
     */
    @Override
    protected void lazyLoad() {
        initHomeHotVod(homeHotVodAdapter);
        Toast.makeText(baseActivity, "ResourceFrameFragment", Toast.LENGTH_SHORT).show();
    }
}