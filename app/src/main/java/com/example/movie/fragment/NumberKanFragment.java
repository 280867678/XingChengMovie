package com.example.movie.fragment;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.movie.R;
import com.example.movie.activity.DetailsActivity;
import com.example.movie.adapter.Video360Adapter;
import com.example.movie.adapter.VideoAdapter;
import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.common.BaseFragment;
import com.gyf.barlibrary.ImmersionBar;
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


public class NumberKanFragment extends BaseFragment {
    private int channel_id = 1;
    private int page = 1;
    private int catid;
    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerView;
    @BindView(R.id.video_list_recycler_view)
    public RecyclerView videoList;
    private Video360Adapter adapter;
    private List<Video> list = new ArrayList<>();
//    private String[] listPT ;
    private boolean isLoadMore = false;

    @BindView(R.id.refresh_layout)
    public SmartRefreshLayout mSwipeRefreshLayout;


    public NumberKanFragment() {

    }


    public static NumberKanFragment newInstance(String param, int param2) {
        NumberKanFragment fragment = new NumberKanFragment();
        fragment.catid = param2;
        return fragment;
    }


    @Override
    protected int setContentView() {
        return R.layout.fragment_number_kan;
    }

    @Override
    protected void init() {

        mSwipeRefreshLayout.setRefreshHeader(new ClassicsHeader(baseActivity));
        mSwipeRefreshLayout.setRefreshFooter(new ClassicsFooter(baseActivity));
        mSwipeRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
                isLoadMore = false;
                page = 1;
                getHtml();
//                refreshlayout.finishRefresh(10000/*,false*/);//传入false表示刷新失败
            }
        });
        mSwipeRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                isLoadMore = true;
                page++;
                getHtml();
//                refreshlayout.finishLoadMore(10000/*,false*/);//传入false表示加载失败
            }
        });

        adapter = new Video360Adapter(R.layout.adapter_home_content, list);
        adapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                Video video = list.get(position);
                Toast.makeText(baseActivity,video.getPicture(),Toast.LENGTH_LONG).show();

//                Intent intent = new Intent(baseActivity, DetailsActivity.class);
//
//                intent.putExtra("albumId", video.getAlbumId());
//                intent.putExtra("cat", catid);
////                intent.putExtra("pt", listPT);
//                intent.putExtra("NumberKan", 360);
//
//                startActivity(intent);
            }
        });
        adapter.setOnItemClickListener(new Video360Adapter.OnItemClickListener() {
            @Override
            public void OnClick(Video video) {
//                Toast.makeText(baseActivity,video.getPicture(),Toast.LENGTH_LONG).show();
                Intent intent = new Intent(baseActivity, DetailsActivity.class);

                intent.putExtra("albumId", video.getAlbumId());
                intent.putExtra("cat", catid);
//                intent.putExtra("pt", listPT);
                intent.putExtra("NumberKan", 360);

                startActivity(intent);

            }
        });
//        adapter.setOnLoadMoreListener(this, mRvMovie);
//        adapter.setLoadMoreView(new CustomLoadMoreView());


        GridLayoutManager gridLayoutManager = new GridLayoutManager(baseActivity, 3);
//        this.videoList.addItemDecoration(new FirstFragment.GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        videoList.setLayoutManager(gridLayoutManager);
        //开启列表加载动画
//        adapter.openLoadAnimation(BaseQuickAdapter.LOAD_MORE_VIEW);
        //重复执行
//        adapter.isFirstOnly(false);
        videoList.setAdapter(adapter);
    }

    @Override
    protected void lazyLoad() {
        getHtml();
    }

    public void getHtml() {
//        String url = "https://api.web.360kan.com/v1/filter/list?catid="+catid+"{rank=}"+"&pageno="+page;
//        url=url.replace("{rank=}","&rank=ranklatest");
        String url = "https://api.web.360kan.com/v1/filter/list?catid=" + catid + "&rank=ranklatest" + "&pageno=" + page;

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
                    String data = root.getString("data");
                    if (data == null) {
                        Toast.makeText(baseActivity, root.getString("msg"), Toast.LENGTH_LONG).show();
                        return;
                    }
                    JSONObject rootData = JSONObject.parseObject(data);
                    //获得数组类型的属性
                    //获得整型数据
//                    int code = root.getInteger("has_next");
//                    if (code == 0) {
//                        Toast.makeText(baseActivity, "没有更多数据！！！", Toast.LENGTH_LONG).show();
//                        if (isLoadMore) {
//                            mSwipeRefreshLayout.finishLoadMore(false);
//                        } else {
//                            mSwipeRefreshLayout.finishRefresh(false);
//                        }
//                        return;
//                    }

                    //获得数组类型的属性
                    JSONArray list = rootData.getJSONArray("movies");
                    List<Video> lists = new ArrayList<>();
                    //遍历数组
                    for (int i = 0; i < list.size(); i++) {
                        Video video = new Video();
                        JSONObject obj = (JSONObject) list.get(i);
                        video.setActor(obj.getString("comment"));
                        String pic = obj.getString("cover");
                        if (!pic.contains("http") && !pic.contains("//")) {
                            pic = "http://" + pic;
                        }else if(!pic.contains("http")){
                            pic = "http:" + pic;
                        }
                        video.setPicture(pic);
                        video.setPictureGift(pic);
                        video.setTitle(obj.getString("title"));
//                        video.setShowDate(obj.getString("showDate"));
                        String score = obj.getString("score");
                        video.setScore(score);
//                        String play_url=obj.getString("showDate");


                        video.setAlbumId(obj.getString("id"));
                        lists.add(video);

//                        String pt = obj.getString("playlink_sites").replace("[","").replace("]","");
//
//                        listPT=pt.split(",");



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
                        list.addAll(newData);
                        adapter.addData(newData);
                        mSwipeRefreshLayout.finishLoadMore(true);
//                        adapter.loadMoreComplete();
                    } else {
                        list=newData;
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











}


