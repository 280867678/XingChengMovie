package com.example.movie.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.movie.R;
import com.example.movie.adapter.VideoAdapter;
import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.common.BaseActivity;
import com.example.movie.fragment.FirstFragment;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

public class SearchActivity extends BaseActivity {
    @BindView(R.id.et_search)
    public EditText etSearch;
    @BindView(R.id.flyt_history)
    public FrameLayout flytHistory;
    @BindView(R.id.llyt_app_bar)
    public LinearLayout llytAppbar;
    @BindView(R.id.tv_channel)
    public TextView tvChannel;

    @BindView(R.id.video_list)
    public RecyclerView videoList;


    private VideoAdapter adapter;
    private List<Video> list = new ArrayList<>();
    int page=1;


    @Override
    public int getContentViewResId() {
        return R.layout.activity_search;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        ImmersionBar.with(this).transparentNavigationBar().statusBarDarkFont(true).init();
        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == 3 || (event != null && event.getKeyCode() == 66)) {
                    search(null);
                    return true;
                }
                return false;
            }
        });

        adapter = new VideoAdapter(baseActivity, list);
        adapter.setOnItemClickListener(new VideoAdapter.OnItemClickListener() {
            @Override
            public void OnClick(Video video) {
                Intent intent = new Intent(baseActivity, DetailsActivity.class);
                intent.putExtra("albumId", video.getAlbumId());

                    intent.putExtra("type", video.getType());

                startActivity(intent);
            }
        });

        GridLayoutManager gridLayoutManager = new GridLayoutManager(baseActivity, 3);
//        this.videoList.addItemDecoration(new FirstFragment.GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        videoList.setLayoutManager(gridLayoutManager);
        videoList.setAdapter(adapter);


    }

    @OnClick({R.id.iv_top_back, R.id.iv_search})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_search) {
            search(null);
        } else if (id != R.id.iv_top_back) {
        } else {
            finish();
        }
    }


    public void search(String str) {

        if (TextUtils.isEmpty(str)) {
            str = this.etSearch.getText().toString();
        } else {
            this.etSearch.setText(str);
            this.etSearch.setSelection(str.length());
        }
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(baseActivity, "请输入搜索内容", Toast.LENGTH_LONG).show();

        }
        this.etSearch.clearFocus();

        this.flytHistory.setVisibility(View.GONE);
        Toast.makeText(baseActivity, str, Toast.LENGTH_SHORT).show();

        page=1;
        searchData();
    }

    private void searchData() {
        String url="http://search.video.iqiyi.com/o?if=html5&pageNum="+page+"&pageSize=20&key="+etSearch.getText().toString();
        OkGo.<String>get(url).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                if (!response.body().isEmpty() && response.body() != null) {
                    //最顶层的JSON对象
                    JSONObject root = JSONObject.parseObject(response.body());
                    String data=root.getString("data");
                    JSONObject objdata = JSONObject.parseObject(data);
                    String docinfos1=objdata.getString("docinfos");
//获得数组类型的属性
                    JSONArray list = JSONObject.parseArray(docinfos1);

                    List<Video> lists = new ArrayList<>();
                    //遍历数组
                    for (int i = 0; i < list.size(); i++) {
                        Video video = new Video();
                        JSONObject obj1 = (JSONObject) list.get(i);

                        String albumDocInfo=obj1.getString("albumDocInfo");
                        JSONObject obj = JSONObject.parseObject(albumDocInfo);
                        String channel=obj.getString("channel");
                        String[] sp=channel.replaceAll("\"","").split(",");
                        video.setType(Integer.parseInt(sp[1]));
                        video.setActor(obj.getString("star"));
                        video.setPicture(obj.getString("albumHImage"));
                        video.setPictureGift(obj.getString("albumHImage"));
                        video.setTitle(obj.getString("albumTitle"));
                        video.setShowDate(obj.getString("showDate"));
                        String score = obj.getString("score");
                        video.setScore(score);
//                        String play_url=obj.getString("showDate");
//                        String[]sp=play_url.split(";");
//                        Log.e("album_idKKKKKKKKKK0000album_id",obj.getString("album_id"));
//                        Log.e("album_idKKKKKKKKKK",sp[sp.length-1]);
                        video.setAlbumId(obj.getString("album_id"));
                        lists.add(video);

//                        System.out.print("账号："+obj.getIntValue("id")+"\t");
//                        System.out.println("姓名："+obj.getString("name"));
                    }
                    if (lists.size() == 0) {
                        Toast.makeText(baseActivity, "没获取导数据！", Toast.LENGTH_SHORT).show();
                    }
                    Message msg = Message.obtain();
                    msg.what = 0;
                    msg.obj = lists;
                    handler.sendMessage(msg);

                }
            }
        });
    }
    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    List<Video> newData = (List<Video>) message.obj;

                        adapter.setNewData(newData);

                    break;

                case 10:
//                    mSwipeRefreshLayout.setRefreshing(false);
//                    View convertView = EmptyViewUtils.setEmptyView(getActivity(), adapter,
//                            R.layout.empty_request_fail);
//                    if (convertView == null) {
//                        break;
//                    }
//                    convertView.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            showLoading();
//                        }
//                    });
                    break;

                default:
                    break;
            }
            return false;
        }
    });

    public static class GridSpanDecoration extends RecyclerView.ItemDecoration {
        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public GridSpanDecoration(int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

        @SuppressLint("WrongConstant")
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int spanCount = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
            GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
            int spanIndex = layoutParams.getSpanIndex();
            int spanSize = layoutParams.getSpanSize();
            int i = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (spanIndex != 0) {
                i /= 2;
            }
            rect.left = i;
            int i2 = spanIndex + spanSize;
            int i3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (i2 != spanCount) {
                i3 /= 2;
            }
            rect.right = i3;
            int i4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            rect.top = i4 / 2;
            rect.bottom = i4 / 2;
            if (recyclerView.getLayoutDirection() == 1) {
                int i5 = rect.left;
                rect.left = rect.right;
                rect.right = i5;
            }
        }
    }

}