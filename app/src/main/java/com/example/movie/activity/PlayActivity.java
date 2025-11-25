package com.example.movie.activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.palette.graphics.Palette;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.ctetin.expandabletextviewlibrary.ExpandableTextView;
import com.example.movie.R;
import com.example.movie.adapter.EpisodeAdapter;
import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.common.BaseActivity;
import com.example.movie.utils.DpxUtil;
import com.example.movie.utils.SPUtils;
import com.example.movie.view.MyScrollView;
import com.github.florent37.glidepalette.BitmapPalette;
import com.github.florent37.glidepalette.GlidePalette;
import com.gyf.barlibrary.ImmersionBar;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.ijk.IjkPlayerFactory;
import xyz.doikki.videoplayer.player.AndroidMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;
import xyz.doikki.videoplayer.sniffer.VideoSniffer;


public class PlayActivity extends BaseActivity {
    Video video;
    List<Video> list;
    int index;
    @BindView(R.id.rl_bg)
    public LinearLayout f6335d;
    public Palette.Swatch t;
    @BindView(R.id.qiehuan)
    public Button ijkButton;
    @BindView(R.id.player)
    public VideoView videoView;
    @BindView(R.id.exp_textview)
    public ExpandableTextView expText;
    @BindView(R.id.rv_details)
    public RecyclerView rvDetails;
    EpisodeAdapter episodeAdapter;
    @BindView(R.id.iv_imgs)
    public ImageView ivImgs;
    @BindView(R.id.tvJX)
    public TextView tvJX;

    private String playUrl;



    int anInt=0;

//    @BindView(R.id.video_list_recycler_view)
//    public Toolbar f6344m;
//this.f6344m = (Toolbar) findViewById(R.id.toolbar);
//        this.a = (ImageView) findViewById(R.id.iv_bg);
//        this.b = (ImageView) findViewById(R.id.iv_pic);
//        this.f6335d = (FrameLayout) findViewById(R.id.rl_bg);
////        this.f6343l = (TextView) findViewById(R.id.tv_title);
//        this.f6338g = (TextView) findViewById(R.id.tv_year);
//        this.f6339h = (TextView) findViewById(R.id.tv_district);
//        this.f6340i = (TextView) findViewById(R.id.tv_type);
//    TextView textView = (TextView) findViewById(R.id.tv_size);
//        this.f6341j = (TextView) findViewById(R.id.tv_activist);
//        this.f6342k = (TextView) findViewById(R.id.tv_performance);
//        this.f6337f = (TextView) findViewById(R.id.tv_name);
//        this.f6336e = (TextView) findViewById(R.id.tv_gd);
//        this.E = (RecyclerView) findViewById(R.id.rv_yy);
//        this.M = (RecyclerView) findViewById(R.id.rv_details);
//        this.f6334c = (ImageView) findViewById(R.id.iv_radius);
//        this.n = (ExpandableTextView) findViewById(R.id.ep_03);


    @Override
    public int getContentViewResId() {
        return R.layout.activity_play;
    }

    @SuppressLint("ResourceType")
    @Override
    public void init(Bundle savedInstanceState) {
        index = getIntent().getIntExtra("index", 0);
        list = (List<Video>) getIntent().getSerializableExtra("list");
        video = (Video) getIntent().getSerializableExtra("video");
        Glide.with(baseActivity).load(video.getPicture()).into(ivImgs);
        Glide.with(baseActivity).load(video.getPicture())
                .listener(GlidePalette.with(video.getPicture())
                        .use(GlidePalette.Profile.MUTED_DARK).intoCallBack(new BitmapPalette.CallBack() {
                            @Override
                            public void onPaletteLoaded(@Nullable Palette palette) {
                                Palette.Swatch swatch= palette.getMutedSwatch();
                                f6335d.setBackgroundColor(swatch.getRgb());
                            }
                        })
                        .intoBackground(ivImgs)
                        .crossfade(true)
                ).into(ivImgs);


//        ImmersionBar.with(this).navigationBarDarkIcon(true).transparentNavigationBar().init();
        ImmersionBar.with(this).transparentNavigationBar().init();

//        Bitmap bitmap = ((BitmapDrawable) ivImgs.getDrawable()).getBitmap();
//        Palette.from(bitmap).generate(new Palette.PaletteAsyncListener() {
//            @Override
//            public void onGenerated(@Nullable Palette palette) {
//                t = palette.getMutedSwatch();
////                //获取到柔和的深色的颜色（可传默认值）
////                int darkMutedColor = palette.getDarkMutedColor(Color.BLUE);//如果分析不出来，则返回默认颜色
////                //获取到柔和的明亮的颜色（可传默认值）
////                int lightMutedColor = palette.getLightMutedColor(Color.BLUE);
////                //获取到活跃的深色的颜色（可传默认值）
////                int darkVibrantColor = palette.getDarkVibrantColor(Color.BLUE);
////                //获取到活跃的明亮的颜色（可传默认值）
////                int lightVibrantColor = palette.getLightVibrantColor(Color.BLUE);
////                //获取图片中一个最柔和的颜色（可传默认值）
////                int mutedColor = palette.getMutedColor(Color.BLUE);
////                //获取图片中最活跃的颜色（也可以说整个图片出现最多的颜色）（可传默认值）
////                int vibrantColor = palette.getVibrantColor(Color.BLUE);
////                //获取某种特性颜色的样品
////                Palette.Swatch lightVibrantSwatch = palette.getVibrantSwatch();
////                //谷歌推荐的：图片的整体的颜色rgb的混合值---主色调
////                int rgb = lightVibrantSwatch.getRgb();
////                //谷歌推荐：图片中间的文字颜色
////                int bodyTextColor = lightVibrantSwatch.getBodyTextColor();
////                //谷歌推荐：作为标题的颜色（有一定的和图片的对比度的颜色值）
////                int titleTextColor = lightVibrantSwatch.getTitleTextColor();
////                //颜色向量
////                float[] hsl = lightVibrantSwatch.getHsl();
////                //分析该颜色在图片中所占的像素多少值
////                int population = lightVibrantSwatch.getPopulation();
////
////                tv1.setText("darkMutedColor");
////                tv1.setBackgroundColor(darkMutedColor);
////                tv2.setText("lightMutedColor");
////                tv2.setBackgroundColor(lightMutedColor);
////                tv3.setText("darkVibrantColor");
////                tv3.setBackgroundColor(darkVibrantColor);
////                tv4.setText("lightVibrantColor");
////                tv4.setBackgroundColor(lightVibrantColor);
////                tv5.setText("mutedColor");
////                tv5.setBackgroundColor(mutedColor);
////                tv6.setText("vibrantColor");
////                tv6.setBackgroundColor(vibrantColor);
//            }
//        });


        f6335d.setBackgroundColor(getResources().getColor(R.color.details_bg));

        ijkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(videoView.isPlaying()){
                    videoView.release();
                }
                if (anInt==0){
                    //使用IjkPlayer解码
//                    videoView.setPlayerFactory(IjkPlayerFactory.create());
                    VideoViewManager.setConfig(VideoViewConfig.newBuilder()
                            //使用使用IjkPlayer解码
                .setPlayerFactory(IjkPlayerFactory.create())
                            .build());
                    anInt=1;
                    ijkButton.setText("IJK");
                }else if (anInt==1){
//使用ExoPlayer解码
//                    videoView.setPlayerFactory(ExoMediaPlayerFactory.create());
                    VideoViewManager.setConfig(VideoViewConfig.newBuilder()
                            //使用ExoPlayer解码
                            .setPlayerFactory(ExoMediaPlayerFactory.create())
                            .build());
                    anInt=2;
                    ijkButton.setText("EXO");

                }else if (anInt==2){
                    //使用MediaPlayer解码
//                    videoView.setPlayerFactory(AndroidMediaPlayerFactory.create());
                    VideoViewManager.setConfig(VideoViewConfig.newBuilder()
                            //使用MediaPlayer解码
                .setPlayerFactory(AndroidMediaPlayerFactory.create())
                            .build());
                    anInt=0;
                    ijkButton.setText("AndroidMedia");
                }
                videoView.setUrl(video.getTitle(),playUrl);
                videoView.start();
            }
        });
        if (list != null && video != null) {
            expText.setContent(video.getDescription());
            GridLayoutManager gridLayoutManager= new GridLayoutManager(this, 4);


            this.rvDetails.addItemDecoration(new GridSpanDecoration(DpxUtil.dpx(15)));

//            this.rvDetails.addItemDecoration(new GridSpanDecoration(DpxUtil.dpx(15)));
            this.rvDetails.setLayoutManager(gridLayoutManager);
            episodeAdapter = new EpisodeAdapter(this,list,true);
            episodeAdapter.onItemClickListener = new EpisodeAdapter.OnItemClickListener() {
//                @Override
                public void OnItemClick(Video videos, List<Video> list, int i) {
                    video = videos;
                    initData();
                }


            };
            this.rvDetails.setAdapter(episodeAdapter);

            initData();
        }
    }

    private void initData() {
        SharedPreferences sharedPreferences= getSharedPreferences("data", Context.MODE_PRIVATE);
        String jx=sharedPreferences.getString("jx","");
        if(jx != null){
            video.setLink(jx+video.getLink());
        }
        tvJX.setText("");
        VideoSniffer.getInstance(new VideoSniffer.SnifferListener() {
            @Override
            public void onCaptureKey(@NonNull String url, @Nullable String title, @Nullable Map<String, String> hashMap) {
               runOnUiThread(new Runnable() {
                   @Override
                   public void run() {
                       tvJX.append("\n\r"+url);
                       playUrl=url;
                       videoView.setUrl(playUrl,video.getTitle());
                       videoView.start();
                   }
               });
            }

            @Override
            public void onTimeout(String url) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(baseActivity, "解析失败！！！"+url, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        })
                .addKeyWord(".m3u8")
                .addKeyWord(".mp4")
                .addKeyWord(".flv")
                .parseUrl(video.getLink(), 300000);
    }




    @Override
    protected void onPause() {
        super.onPause();
        videoView.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        videoView.resume();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        videoView.release();
    }


    @Override
    public void onBackPressed() {
        if (!videoView.onBackPressed()) {
            super.onBackPressed();
        }
    }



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