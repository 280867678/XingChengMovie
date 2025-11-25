package com.example.movie.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.movie.R;
import com.example.movie.activity.DetailsActivity;
import com.example.movie.activity.PlayActivity;
import com.example.movie.adapter.MovieTagListAdapter;
import com.example.movie.adapter.VideoAdapter;

import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.bean.iqiyi.tabtag.Data;
import com.example.movie.bean.iqiyi.tabtag.Tags;
import com.example.movie.common.BaseFragment;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


public class FirstFragment extends BaseFragment {
    private  int channel_id = 1;
    private  int page = 1;
//    private  String url = "https://mesh.if.iqiyi.com/portal/videolib/pcw/data?version=1.0&ret_num=30&page_id="+page+"&channel_id="+channel_id;

    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerView;
    @BindView(R.id.video_list_recycler_view)
    public RecyclerView videoList;


    @BindView(R.id.refresh_layout)
    public SmartRefreshLayout mSwipeRefreshLayout;

//    @BindView(R.id.rlyt_bg)
//    public RelativeLayout rlytBg;

    private  Data data;
    private  String Tag_param="";
    private  String tagString="";
    private VideoAdapter adapter;
    private List<Video> list = new ArrayList<>();
    private boolean isLoadMore = false;

    public FirstFragment() {
        // Required empty public constructor
    }

    public static FirstFragment newInstance(Data data) {
        FirstFragment fragment = new FirstFragment();
        fragment.data=data;
        fragment.channel_id=data.getChannelId();
        return fragment;
    }

//    @Override
//    public void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        if (getArguments() != null) {
//            this.data = (Data) getArguments().getSerializable("data");
//            this.channel_id=this.data.getChannelId();
//        }
//    }


    @Override
    protected int setContentView() {
        return R.layout.fragment_first;
    }

//    private void upUrl() {
//        StringBuffer sb = new StringBuffer(url);
////        sb.append("&page_id=").append(page);
////        sb.append("&channel_id=").append(data.getChannelId());
//        if(tags != null){
//            if(!tags.getQuery_param().isEmpty()){
//                sb.append(tags.getQuery_param());
//            }
//
//        }
//    url=sb.toString();
////        url = url.replace("{page_id=}", "{page_id=}" + page)
////                .replace("{channel_id=}", "{channel_id=}" + 1)
////                .replace("{mode=}", "{mode=}" + 24);
//    }


    @Override
    protected void init() {
//        GridLayoutManager gridLayoutManager = new GridLayoutManager(baseActivity, tagsList.size());
//        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
//            @Override
//            public int getSpanSize(int position) {
//                return position == 0 ? 3 : 1;
//            }
//        });
//        StringBuffer sb = new StringBuffer(url);
//        sb.append("&page_id=").append(page);
//        sb.append("&channel_id=").append(data.getChannelId());
//        url=sb.toString();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(baseActivity);
        linearLayoutManager.setOrientation(RecyclerView.VERTICAL);
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
//        MovieTvAnimArtListAdapter movieTvAnimArtListAdapter = new MovieTvAnimArtListAdapter(this.Wwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwww, this.Wwwwwwwwwwwww, this.Wwwwwwwwwwww);
//        movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//        movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwww = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//        movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwww = this.Wwwwwwww;


        MovieTagListAdapter movieTagListAdapter = new MovieTagListAdapter(baseActivity, data.getTags());
//        movieTagListAdapter.tagsListOnClickListener=new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
        movieTagListAdapter.setTagsListOnClickListener(new MovieTagListAdapter.TagsListOnClickListener() {
            @Override
            public void OnClick(Tags tag) {
//                List<Tags> t = tag.getTags();
//                if(t!=null &&t.size()>0){
//                    int i=0;
//                    for (Tags a:t) {
//                        Log.e("Tag:"+i, a.getText());
//                        Log.e("Tag:"+i, a.getQuery_param());
//                        Log.e("Tag:"+i, a.getQuery_value());
//                        Log.e("Tag:"+i, a.getTag_param());
//                        i++;
//                    }
//                }
                if(!tag.getTag_param().isEmpty()){
                    StringBuffer sb=new StringBuffer("&"+tag.getTag_param());
                    if(!tagString.isEmpty()){
                        tagString.replace(Tag_param,"&"+tag.getTag_param());
                    }else {
                        tagString=sb.toString();
                    }


                }else {
//                    tagString.replace(Tag_param,"");
                }

                Log.e("TagText:", tag.getText());
                Log.e("", "**************************************************************");
                Log.e("TagQuery_param:", tag.getQuery_param());
                Log.e("", "**************************************************************");
                Log.e("TagQuery_value:", tag.getQuery_value());
                Log.e("", "**************************************************************");
                Log.e("TagTag_param:", tag.getTag_param());
                Log.e("", "**************************************************************");
//                tags=genreParcel;
                mSwipeRefreshLayout.setEnabled(true);
                page=1;
                isLoadMore=false;
                getHtml();
                mRecyclerView.smoothScrollToPosition(0);
            }
        });

//                new MovieTagListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tags genreParcel) {
////                CategoryFragment categoryFragment = CategoryFragment.this;
////                categoryFragment.Wwwwwwwwwwwwww = genreParcel;
////                categoryFragment.Wwwwwwwwwwwww = genreParcel2;
////                categoryFragment.Wwwwwwwwwwww = genreParcel3;
//                tags=genreParcel;
//                mRecyclerView.smoothScrollToPosition(0);
////                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
//            }
//        };
//        movieTagListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwww = new MovieTagListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//            @Override
//            public int hashCode() {
//                return super.hashCode();
//            }
//        };
        mRecyclerView.setAdapter(movieTagListAdapter);


        mSwipeRefreshLayout.setRefreshHeader(new ClassicsHeader(baseActivity));
        mSwipeRefreshLayout.setRefreshFooter(new ClassicsFooter(baseActivity));
        mSwipeRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
                isLoadMore = false;
                page = 1;
//                upUrl();
                getHtml();
//                Toast.makeText(baseActivity, "onRefresh" + page, Toast.LENGTH_SHORT).show();
//                Toast.makeText(baseActivity,url+"\n\r page:"+page+"\n\r channel_id:"+channel_id,Toast.LENGTH_SHORT).show();
//                refreshlayout.finishRefresh(10000/*,false*/);//传入false表示刷新失败
            }
        });
        mSwipeRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                isLoadMore = true;
                page++;
//                upUrl();
                getHtml();
//                Toast.makeText(baseActivity,url+"\n\r page:"+page+"\n\r channel_id:"+channel_id,Toast.LENGTH_SHORT).show();
//                Toast.makeText(baseActivity, "onLoadMore" + page, Toast.LENGTH_SHORT).show();
//                refreshlayout.finishLoadMore(10000/*,false*/);//传入false表示加载失败
            }
        });


//        mSwipeRefreshLayout.setRefreshing(true);
//        mSwipeRefreshLayout.setEnabled(false);
//        mSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
//            @Override
//            public void onRefresh() {
//                if (mSwipeRefreshLayout == null) {
//                    return;
//                }
//                if (mSwipeRefreshLayout.isEnabled()) {
//                    if (isLoadMore) {
////                        if (page >= totalPage) {
//////                            adapter.loadMoreEnd();
////                            isLoadMore = false;
////                            return;
////                        }
//                        page++;
//                    } else {
//                        mSwipeRefreshLayout.setRefreshing(true);
//                        page = 1;
//                    }
//                    getHtml();
//                } else {
//                    mSwipeRefreshLayout.setEnabled(false);
//                }
//            }
//
//            @Override
//            public void onLoadMoreRequested() {
//                isLoadMore = true;
//                onRefresh();
//            }
//        });
//
//        mSwipeRefreshLayout.setLo


        adapter = new VideoAdapter(baseActivity, list);
        adapter.setOnItemClickListener(new VideoAdapter.OnItemClickListener() {
            @Override
            public void OnClick(Video video) {

                Intent intent = new Intent(baseActivity, DetailsActivity.class);
//                intent.putExtra("url", "https:"+videoEntity.getPageUrl());
//                intent.putExtra("imgUrl", "https:"+videoEntity.getImageUrl().replace(".jpg","_480_270.jpg?caplist=jpg,webp"));
//                intent.putExtra("type", type);
                intent.putExtra("albumId", video.getAlbumId());
                if(channel_id==1){
                    intent.putExtra("type", 1);
                }else {
                    intent.putExtra("type", 0);
                }
                startActivity(intent);
//                API： https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=[albumId]&page=1&size=[每页数据数]&callback=
//                请求示例：https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=248744001&page=1&size=40&callback=
//                参数	必选填	备注
//                aid	必填	[albumId]
//                page
//                size	必填	[每页数据数]
//                callback	选填
//                https://www.codenong.com/cs106281062/
            }
        });
//        adapter.setOnLoadMoreListener(this, mRvMovie);
//        adapter.setLoadMoreView(new CustomLoadMoreView());


        GridLayoutManager gridLayoutManager = new GridLayoutManager(baseActivity, 3);
        this.videoList.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        videoList.setLayoutManager(gridLayoutManager);
        //开启列表加载动画
//        adapter.openLoadAnimation(BaseQuickAdapter.LOAD_MORE_VIEW);
        //重复执行
//        adapter.isFirstOnly(false);
        videoList.setAdapter(adapter);


//        videoList
    }


    @Override
    protected void lazyLoad() {

//        Toast.makeText(baseActivity,url+"\n\r page:"+page+"\n\r channel_id:"+channel_id,Toast.LENGTH_SHORT).show();
        getHtml();
    }

    public void getHtml() {
       String url = "https://mesh.if.iqiyi.com/portal/videolib/pcw/data?version=1.0&ret_num=30&page_id="+page+"&channel_id="+channel_id;
       if(channel_id == 0){
           url=url+"&tagName="+data.getTags().get(0).getText();
       }
        StringBuffer sb=new StringBuffer(url);
        if(!tagString.isEmpty()){
            sb.append(tagString);
            url=sb.toString();
        }


       //        tv.setText(mParam1);
//        Toast.makeText(baseActivity, "FirstFragment"+mParam1, Toast.LENGTH_SHORT).show();
//        StringBuffer sb=new StringBuffer();
//        for (Tags t:tagsList) {
//            sb.append(t.getGroup()).append("\n\r");
//            for (Tags h:t.getTags()) {
//                sb.append(h.getText()).append("\n\r");
//
//            }
//        }
//        tv.append("\n\r"+sb.toString());
//        String urls = url.replace("{", "").replace("}", "");
        OkGo.<String>get(url).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                if (!response.body().isEmpty() && response.body() != null) {
//                    Object parse1 = JSON.parse(response.body());
//                    String s = parse1.toString();
//                    Movie movie=  JSON.parseObject(s, Movie.class);


//                    //JSON对象通常被序列化，也就是字符串形式
//                    String jsonstr = "{code:0,msg:'查询用户信息' , user:{id:12,name:'Herrona'},list:[{id:1,name:'yg'},{id:2,name:'yf'}]}";
//                    //最顶层的JSON对象
//                    JSONObject root = JSONObject.parseObject(jsonstr);
//                    System.out.println("json数据："+root);
//                    //获得整型数据
//                    int code = root.getInteger("code");
//                    //获得字符串型数据
//                    String msg = root.getString("msg");
//                    System.out.println("代码："+code);
//                    System.out.println("消息："+msg);
//                    //获得对象
//                    JSONObject user =  root.getJSONObject("user");
//                    System.out.println("学号：" + user.getInteger("id"));
//                    System.out.println("姓名：" + user.getString("name"));
//                    //获得数组类型的属性
//                    JSONArray list =  root.getJSONArray("list");
//                    //遍历数组
//                    for(int i=0;i<list.size();i++) {
//                        JSONObject obj = (JSONObject) list.get(i);
//                        System.out.print("账号："+obj.getIntValue("id")+"\t");
//                        System.out.println("姓名："+obj.getString("name"));
//                    }
                    //最顶层的JSON对象
                    JSONObject root = JSONObject.parseObject(response.body());
                    //获得数组类型的属性
                    //获得整型数据
                    int code = root.getInteger("has_next");
                    if (code == 0) {
                        Toast.makeText(baseActivity, "没有更多数据！！！", Toast.LENGTH_LONG).show();
                        if (isLoadMore) {
                            mSwipeRefreshLayout.finishLoadMore(false);
                        } else {
                            mSwipeRefreshLayout.finishRefresh(false);
                        }
                        return;
                    }

                    //获得数组类型的属性
                    JSONArray list = root.getJSONArray("data");
                    List<Video> lists = new ArrayList<>();
                    //遍历数组
                    for (int i = 0; i < list.size(); i++) {
                        Video video = new Video();
                        JSONObject obj = (JSONObject) list.get(i);
                        video.setActor(obj.getString("desc"));
                        video.setPicture(obj.getString("image_url_normal"));
                        video.setPictureGift(obj.getString("image_url_dynamic_normal"));
                        video.setTitle(obj.getString("title"));
                        video.setShowDate(obj.getString("showDate"));
                        String score = obj.getString("score");
                        video.setScore(score);
                        String play_url=obj.getString("showDate");
                        String[]sp=play_url.split(";");
                        Log.e("album_idKKKKKKKKKK0000album_id",obj.getString("album_id"));
                        Log.e("album_idKKKKKKKKKK",sp[sp.length-1]);
                        video.setAlbumId(obj.getString("album_id"));
                        lists.add(video);

//                        System.out.print("账号："+obj.getIntValue("id")+"\t");
//                        System.out.println("姓名："+obj.getString("name"));
                    }
                    //使用JSON.parseArray返回List。


//                    list.addAll(lists);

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
                    if (isLoadMore) {
                        adapter.addData(newData);
                        mSwipeRefreshLayout.finishLoadMore(true);
//                        adapter.loadMoreComplete();
                    } else {
                        adapter.setNewData(newData);
                        mSwipeRefreshLayout.finishRefresh(true);
//                        mSwipeRefreshLayout.setRefreshing(false);
                    }
                    adapter.notifyDataSetChanged();
//                    isLoadMore = false;
//                    mSwipeRefreshLayout.setEnabled(true);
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