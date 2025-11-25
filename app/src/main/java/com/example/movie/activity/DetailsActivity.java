package com.example.movie.activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.ctetin.expandabletextviewlibrary.ExpandableTextView;
import com.example.movie.R;
import com.example.movie.adapter.EpisodeAdapter;
import com.example.movie.bean.iqiyi.movie.JS;
import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.common.BaseActivity;
import com.example.movie.utils.DpxUtil;
import com.example.movie.view.MyScrollView;
import com.github.florent37.glidepalette.BitmapPalette;
import com.github.florent37.glidepalette.GlidePalette;
import com.gyf.barlibrary.ImmersionBar;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import butterknife.BindView;

public class DetailsActivity extends BaseActivity {
    private String albumId;
    private int NumberKan;
    private int cat;
    private String[] pt;

    private int type = 0;
    @BindView(R.id.rl_bg)
    public FrameLayout f6335d;

    @BindView(R.id.tv_gd)
    public TextView tvGd;

    @BindView(R.id.tv_name)
    public TextView tvName;

    @BindView(R.id.tv_year)
    public TextView tvYear;

    @BindView(R.id.tv_district)
    public TextView tvDistrict;

    @BindView(R.id.tv_type)
    public TextView tvType;

    @BindView(R.id.tv_activist)
    public TextView tvActivist;

    @BindView(R.id.tv_performance)
    public TextView tvPerformance;

    //    @BindView(R.id.video_list_recycler_view)
//    public TextView f6343l;
    @BindView(R.id.iv_bg)
    public ImageView ivBg;
    @BindView(R.id.iv_pic)
    public ImageView ivPic;
    @BindView(R.id.rv_details)
    public RecyclerView rvDetails;
    @BindView(R.id.rv_yy)
    public RecyclerView rvYy;
    @BindView(R.id.ep_03)
    public ExpandableTextView expText;
    EpisodeAdapter episodeAdapter;

    @Override
    public int getContentViewResId() {
        return R.layout.activity_details;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        albumId = getIntent().getStringExtra("albumId");
//        pt = getIntent().getStringArrayExtra("pt");
        NumberKan = getIntent().getIntExtra("NumberKan", 0);
        cat = getIntent().getIntExtra("cat", 0);
        type = getIntent().getIntExtra("type", 0);
        ImmersionBar.with(this).transparentNavigationBar().statusBarDarkFont(true).init();
        this.tvGd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(DetailsActivity.this, SearchActivity.class);
//                intent.putExtra("movie_name", w);
//                startActivity(intent);
//                overridePendingTransition(17432576, 17432577);
            }
        });
//        this.p = (this.a.getLayoutParams().height - this.f6344m.getLayoutParams().height) - ImmersionBar.getStatusBarHeight(this);
//        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
//        this.H = linearLayoutManager;
//        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
        episodeAdapter = new EpisodeAdapter(this, new ArrayList<>(), true);
        episodeAdapter.onItemClickListener = new EpisodeAdapter.OnItemClickListener() {
            @Override
            public void OnItemClick(Video video, List<Video> list, int i) {
//                Toast.makeText(baseActivity, video.getPicture(), Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(baseActivity, PlayActivity.class);
//                intent.putExtra("url", "https:"+videoEntity.getPageUrl());
//                intent.putExtra("imgUrl", "https:"+videoEntity.getImageUrl().replace(".jpg","_480_270.jpg?caplist=jpg,webp"));
//                intent.putExtra("type", type);
                intent.putExtra("video", video);

                Bundle bundle = new Bundle();
                bundle.putSerializable("list", (Serializable) list);
                intent.putExtras(bundle);
                intent.putExtra("index", i);

                startActivity(intent);
            }


        };
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);


        this.rvDetails.addItemDecoration(new GridSpanDecoration(DpxUtil.dpx(15)));
        this.rvDetails.setLayoutManager(gridLayoutManager);
//        ActivistAdapter activistAdapter = new ActivistAdapter(R.layout.yy_item, this.G);
//        this.F = activistAdapter;
        this.rvDetails.setAdapter(episodeAdapter);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this);
//        this.P = linearLayoutManager2;
//        this.M.setLayoutManager(linearLayoutManager2);
//        DetailsAdapter detailsAdapter = new DetailsAdapter(R.layout.api_item, this.O);
//        this.N = detailsAdapter;
//        this.M.setAdapter(detailsAdapter);
//        this.N.b0(new h());
        MyScrollView myScrollView = findViewById(R.id.scrollView);
        myScrollView.setOnScrollListener(new MyScrollView.OnScrollListener() {
            @Override
            public void OnScroll(int i2) {
//                if (i2 <= p) {
//                    float f2 = i2 / p;
//                    if (t == null) {
//                        f6344m.setBackgroundColor(getResources().getColor(R.color.details_bg));
//                    } else if (c.h.a.c.k.a(DetailsActivity.this)) {
//                        f6344m.setBackgroundColor(getResources().getColor(R.color.details_bg));
//                    } else {
//                        f6344m.setBackgroundColor(t.getRgb());
//                    }
//                    f6344m.setAlpha(f2);
//                    f6343l.setVisibility(8);
//                    f6334c.setVisibility(8);
//                    return;
//                }
//                if (t == null) {
//                    f6344m.setBackgroundColor(getResources().getColor(R.color.details_bg));
//                } else if (c.h.a.c.k.a(DetailsActivity.this)) {
//                    f6344m.setBackgroundColor(getResources().getColor(R.color.details_bg));
//                } else {
//                    f6344m.setBackgroundColor(t.getRgb());
//                }
//                f6344m.setAlpha(1.0f);
//                f6343l.setVisibility(0);
//                f6334c.setVisibility(0);
            }
        });
//        this.f6334c.setOnClickListener(new j(this, myScrollView));
//        this.F.c(R.id.iv_radius);
//        this.F.Y(new k());
//        this.F.b0(new l());
        f6335d.setBackgroundColor(getResources().getColor(R.color.details_bg));
        if (NumberKan == 360) {
            initKanData();
        } else {
            if (albumId != null) {
                initData();
            }
        }

    }


    private void initData() {
        //        电视剧
        //                API： https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=[albumId]&page=1&size=[每页数据数]&callback=
//                请求示例：https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=248744001&page=1&size=40&callback=
//                参数	必选填	备注
//                aid	必填	[albumId]
//                page
//                size	必填	[每页数据数]
//                callback	选填
//                https://www.codenong.com/cs106281062/

//        电影https://pcw-api.iqiyi.com/video/video/videoinfowithuser/+ albumId
//        https://pcw-api.iqiyi.com/video/video/videoinfowithuser/1487716836966800?type=2&subkey=1487716836966800&subscribe=1&preview=2&agent_type=1&source=210400&appid=21&authcookie=&uid=&flashuid=f63b6777f4f230461fd43e0190403c0e&cid=1&aid=1487716836966800&tvId=1487716836966800&credentials=false
        String url = "";
        if (type == 1) {
            url = "https://pcw-api.iqiyi.com/video/video/videoinfowithuser/" + albumId;
        } else {
            url = "https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=" + albumId + "&page=1&size=40&callback=";
        }

        OkGo.<String>get(url).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                String str = response.body();
                Log.e("Data:", str);
//                https://blog.csdn.net/qq_42864422/article/details/106951791
                //JSON对象通常被序列化，也就是字符串形式
//                String jsonstr = "{code:0,msg:'查询用户信息' , user:{id:12,name:'Herrona'},list:[{id:1,name:'yg'},{id:2,name:'yf'}]}";
//最顶层的JSON对象
//                JSONObject root = JSONObject.parseObject(jsonstr);
//获得数组类型的属性
//                JSONArray list =  root.getJSONArray("list");

//获得字符串型数据

                //最顶层的JSON对象
                JSONObject root = JSONObject.parseObject(response.body());
                //获得数组类型的属性
                //获得整型数据
                String data = root.getString("data");
                JSONObject dataJSONObject = JSONObject.parseObject(data);


                //获得数组类型的属性
                JSONArray epsodelist = dataJSONObject.getJSONArray("epsodelist");
                List<Video> lists = new ArrayList<>();
                List<JS> listJS = new ArrayList<>();

                String description = "";
                String name = "";
                String imageUrl = "null";
                String publishDate = "";
                if (type == 1) {
                    Video video = new Video();
                    description = dataJSONObject.getString("description");
                    name = dataJSONObject.getString("name");
                    String playUrl = dataJSONObject.getString("playUrl");
                    imageUrl = dataJSONObject.getString("imageUrl");
                    String order = dataJSONObject.getString("order");
                    video.setOrder(name);
                    publishDate = dataJSONObject.getString("publishDate");

//    String data = dataJSONObject.getString("data");
                    video.setTitle(name);
                    video.setDescription(description);
                    video.setPictureGift(imageUrl);
                    video.setPicture(imageUrl);
//    JS js=new JS(order,playUrl);
//    listJS.add(js);
//    video.setJsList(listJS);
                    video.setLink(playUrl);
                    lists.add(video);
                } else {
                    //遍历数组
                    for (int i = 0; i < epsodelist.size(); i++) {
                        Video video = new Video();
                        JSONObject obj = (JSONObject) epsodelist.get(i);
                        description = obj.getString("description");
                        name = obj.getString("name");
                        String playUrl = obj.getString("playUrl");
                        imageUrl = obj.getString("imageUrl");
                        publishDate = dataJSONObject.getString("publishDate");
                        String order = obj.getString("order");
                        video.setOrder("第" + order + "集");

//    String data = dataJSONObject.getString("data");
                        video.setTitle(name);
                        video.setDescription(description);
                        video.setPictureGift(imageUrl);
                        video.setPicture(imageUrl);
//        JS js=new JS(order,playUrl);
//        listJS.add(js);
//        video.setJsList(listJS);
                        video.setLink(playUrl);
                        lists.add(video);
                    }
                }

                String finalImageUrl = imageUrl;
                String finalName = name;
                String finalPublishDate = publishDate;
                String finalDescription = description;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {

                        Glide.with(baseActivity).load(finalImageUrl).into(ivBg);
//                        Glide.with(baseActivity).load(finalImageUrl).into(ivPic);

                        Glide.with(baseActivity).load(finalImageUrl)
                                .listener(GlidePalette.with(finalImageUrl)
                                                .use(GlidePalette.Profile.MUTED_DARK).intoCallBack(new BitmapPalette.CallBack() {
                                                    @Override
                                                    public void onPaletteLoaded(@Nullable Palette palette) {
                                                        Palette.Swatch swatch= palette.getMutedSwatch();

                                                        f6335d.setBackgroundColor(swatch.getRgb());
                                                    }
                                                })
                                                .intoBackground(ivBg)
//                                        .intoTextColor(textView)

//                                        .use(GlidePalette.Profile.VIBRANT)
//                                        .intoBackground(titleView, GlidePalette.Swatch.RGB)
//                                        .intoTextColor(titleView, GlidePalette.Swatch.BODY_TEXT_COLOR)
                                                .crossfade(true)
                                ).into(ivPic);
                        tvName.setText(finalName);
                        tvYear.setText(finalPublishDate);
                        expText.setContent(finalDescription);
                        episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lists);
                        episodeAdapter.notifyDataSetChanged();
                    }
                });

                initBackGroup(finalImageUrl);

                //遍历数组
//                for (int i = 0; i < list.size(); i++) {
//                    Video video = new Video();
//                    JSONObject obj = (JSONObject) list.get(i);
//                    video.setActor(obj.getString("desc"));
//                    video.setPicture(obj.getString("image_url_normal"));
//                    video.setPictureGift(obj.getString("image_url_dynamic_normal"));
//                    video.setTitle(obj.getString("title"));
//                    video.setShowDate(obj.getString("showDate"));
//
//                    String play_url=obj.getString("showDate");
//                    String[]sp=play_url.split(";");
//                    Log.e("album_idKKKKKKKKKK0000album_id",obj.getString("album_id"));
//                    Log.e("album_idKKKKKKKKKK",sp[sp.length-1]);
//                    video.setAlbumId(obj.getString("album_id"));
//                    lists.add(video);
//
////                        System.out.print("账号："+obj.getIntValue("id")+"\t");
////                        System.out.println("姓名："+obj.getString("name"));
//                }
                //使用JSON.parseArray返回List。
            }

        });
    }


    private void initBackGroup(String finalImageUrl) {

        if (finalImageUrl != null) {

//                Glide.with(this).load(finalImageUrl).into(new BitmapImageViewTarget(ivPic){});

        }

    }


    public class GridSpanDecoration extends RecyclerView.ItemDecoration {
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

    private void initKanData() {
        //        电视剧
        //                API： https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=[albumId]&page=1&size=[每页数据数]&callback=
//                请求示例：https://pcw-api.iqiyi.com/albums/album/avlistinfo?aid=248744001&page=1&size=40&callback=
//                参数	必选填	备注
//                aid	必填	[albumId]
//                page
//                size	必填	[每页数据数]
//                callback	选填
//                https://www.codenong.com/cs106281062/

//        电影https://pcw-api.iqiyi.com/video/video/videoinfowithuser/+ albumId
//        https://pcw-api.iqiyi.com/video/video/videoinfowithuser/1487716836966800?type=2&subkey=1487716836966800&subscribe=1&preview=2&agent_type=1&source=210400&appid=21&authcookie=&uid=&flashuid=f63b6777f4f230461fd43e0190403c0e&cid=1&aid=1487716836966800&tvId=1487716836966800&credentials=false
        String url = "https://api.web.360kan.com/v1/detail?cat=" + cat + "&id=" + albumId;


        OkGo.<String>get(url).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                String str = response.body();
                Log.e("Data:", str);
//                https://blog.csdn.net/qq_42864422/article/details/106951791
                //JSON对象通常被序列化，也就是字符串形式
//                String jsonstr = "{code:0,msg:'查询用户信息' , user:{id:12,name:'Herrona'},list:[{id:1,name:'yg'},{id:2,name:'yf'}]}";
//最顶层的JSON对象
//                JSONObject root = JSONObject.parseObject(jsonstr);
//获得数组类型的属性
//                JSONArray list =  root.getJSONArray("list");

//获得字符串型数据

                //最顶层的JSON对象
                JSONObject root = JSONObject.parseObject(response.body());
                //获得数组类型的属性
                //获得整型数据
                String data = root.getString("data");
                JSONObject dataJSONObject = JSONObject.parseObject(data);


                //获得数组类型的属性
//                JSONArray epsodelist = dataJSONObject.getJSONArray("epsodelist");
                List<Video> lists = new ArrayList<>();
                List<JS> listJS = new ArrayList<>();


//                    Video video = new Video();
                String description = dataJSONObject.getString("description");
                String name = dataJSONObject.getString("title");
                String pubdate = dataJSONObject.getString("pubdate");
                String imageUrl = dataJSONObject.getString("cdncover");
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.e("imageUrl:",imageUrl);
                        Glide.with(baseActivity).load(imageUrl).into(ivBg);
                        Glide.with(baseActivity).load(imageUrl).into(ivPic);
                        Glide.with(baseActivity).load(imageUrl)
                                .listener(GlidePalette.with(imageUrl)
                                                .use(GlidePalette.Profile.MUTED_DARK).intoCallBack(new BitmapPalette.CallBack() {
                                                    @Override
                                                    public void onPaletteLoaded(@Nullable Palette palette) {
                                                        Palette.Swatch swatch= palette.getMutedSwatch();
                                                        f6335d.setBackgroundColor(swatch.getRgb());
                                                    }
                                                })
                                                .intoBackground(ivBg)
                                                .crossfade(true)
                                ).into(ivPic);

                        tvName.setText(name);
                        tvYear.setText(pubdate);
                        expText.setContent(description);
                    }
                });
                if (cat == 1) {
                    String playlinksdetail = dataJSONObject.getString("playlinksdetail");
                    JSONObject playlinksdetailJSONObject = JSONObject.parseObject(playlinksdetail);
                    String playlink_sites = dataJSONObject.getString("playlink_sites");
                    pt = playlink_sites.replace("[", "").replace("]", "").split(",");

                    for (int j = 0; j < pt.length; j++) {
                        Log.e("FCXXXXXXXXXXXXXXXXX:", pt[j]);
                        Log.e("FCXXXXXXXXXXXXXXXXX:", pt[j].replaceAll("\"", ""));

                        String epsodelist = playlinksdetailJSONObject.getString(pt[j].replaceAll("\"", ""));
//                            for (int i = 0; i < epsodelist.size(); i++) {
                        if (epsodelist == null) {
                            continue;
                        }
                        Log.e("epsodelist:::" + j, epsodelist);
                        JSONObject obj = JSONObject.parseObject(epsodelist);

                        Video video = new Video();
                        video.setOrder(name);
                        video.setTitle(name);
                        video.setDescription(description);
                        video.setPictureGift(imageUrl);
                        video.setPicture(imageUrl);
                        String order = pt[j].replaceAll("\"", "");
                        String playUrl;
                        if (pt[j].replaceAll("\"", "").equals("qq")) {
                            playUrl = obj.getString("default_url");
                        } else {
                            playUrl = obj.getString("url");
                        }

                        video.setOrder(order);
                        video.setLink(playUrl);
                        lists.add(video);


//                        }

                    }

                } else {
                    String playlink_sites = dataJSONObject.getString("playlink_sites");
                    pt = playlink_sites.replace("[", "").replace("]", "").split(",");


//                    String firstpt = dataJSONObject.getString(pt[0].replaceAll("\"",""));
//                    JSONObject firstptJSONObject = JSONObject.parseObject(firstpt);
                    for (int j = 0; j < pt.length; j++) {
                        Log.e("FCXXXXXXXXXXXXXXXXX:", pt[j]);
                        Log.e("FCXXXXXXXXXXXXXXXXX:", pt[j].replaceAll("\"", ""));

                        String playlinksdetail = dataJSONObject.getString("allepidetail");
                        JSONObject playlinksdetailJSONObject;
                        String ptlist;
                        if (cat == 3) {
                            playlinksdetail = dataJSONObject.getString("defaultepisode");
//                            playlinksdetailJSONObject = JSONObject.parseObject(playlinksdetail);
                            ptlist = playlinksdetail;
                        } else {

                            playlinksdetailJSONObject = JSONObject.parseObject(playlinksdetail);
                            ptlist = playlinksdetailJSONObject.getString(pt[j].replaceAll("\"", ""));
                        }
//                        JSONObject playlinksdetailJSONObject = JSONObject.parseObject(playlinksdetail);


//                            for (int i = 0; i < epsodelist.size(); i++) {
                        if (ptlist == null) {
                            continue;
                        }
//                        JSONObject ptlistJSONObject = JSONObject.parseObject(ptlist);
                        Log.e("FCXXXXXXXXXXXXXXXXX:", ptlist);
                        JSONArray epsodelist = JSONObject.parseArray(ptlist);


//                    //遍历数组
                        for (int i = 0; i < epsodelist.size(); i++) {
                            Video video = new Video();
                            JSONObject obj = (JSONObject) epsodelist.get(i);

                            String playUrl = obj.getString("url");
                            String v_cover = obj.getString("v_cover");
                            String order = obj.getString("playlink_num");

                            video.setOrder("第" + order + "集");

                            video.setTitle(name);
                            video.setDescription(description);
                            video.setPictureGift(imageUrl);
                            video.setPicture(v_cover);
                            video.setLink(playUrl);
                            lists.add(video);
                        }
                    }
                }


                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lists);
                        episodeAdapter.notifyDataSetChanged();
                    }
                });


                //遍历数组
//                for (int i = 0; i < list.size(); i++) {
//                    Video video = new Video();
//                    JSONObject obj = (JSONObject) list.get(i);
//                    video.setActor(obj.getString("desc"));
//                    video.setPicture(obj.getString("image_url_normal"));
//                    video.setPictureGift(obj.getString("image_url_dynamic_normal"));
//                    video.setTitle(obj.getString("title"));
//                    video.setShowDate(obj.getString("showDate"));
//
//                    String play_url=obj.getString("showDate");
//                    String[]sp=play_url.split(";");
//                    Log.e("album_idKKKKKKKKKK0000album_id",obj.getString("album_id"));
//                    Log.e("album_idKKKKKKKKKK",sp[sp.length-1]);
//                    video.setAlbumId(obj.getString("album_id"));
//                    lists.add(video);
//
////                        System.out.print("账号："+obj.getIntValue("id")+"\t");
////                        System.out.println("姓名："+obj.getString("name"));
//                }
                //使用JSON.parseArray返回List。
            }

        });
    }

}