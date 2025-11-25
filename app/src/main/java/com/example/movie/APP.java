package com.example.movie;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.example.movie.utils.SourceList;

import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;

public class APP extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        VideoViewManager.setConfig(VideoViewConfig.newBuilder()
                //使用使用IjkPlayer解码
//                .setPlayerFactory(IjkPlayerFactory.create())
                //使用ExoPlayer解码
                .setPlayerFactory(ExoMediaPlayerFactory.create())
                //使用MediaPlayer解码
//                .setPlayerFactory(AndroidMediaPlayerFactory.create())
                .build());

        SharedPreferences sharedPreferences= getSharedPreferences("data", Context.MODE_PRIVATE);
        String jx=sharedPreferences.getString("jx","");
        if(jx.isEmpty()){
            Log.e("&*******************&&&&&&&&**************&&&&*&***&*&&","JX:null");
            SourceList s = new SourceList();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("jx", s.getApiList().get(0));
            editor.commit();//或者editor.apply();
        }else {
            Log.e("&*******************&&&&&&&&**************&&&&*&***&*&&",jx);
        }
    }










//    2、SharedPreferences的基本使用
//            写入数据
//    创建一个SharedPreferences对象
//    SharedPreferences sharedPreferences= getSharedPreferences(“data”,Context.MODE_PRIVATE);
//    实例化SharedPreferences.Editor对象
//    SharedPreferences.Editor editor = sharedPreferences.edit();
//    将获取过来的值放入文件
//editor.putString(“name”, “Tom”);
//editor.putInt(“age”, 28);
//editor.putBoolean(“marrid”,false);
//    提交
//editor.commit();或者editor.apply();
//    读取数据
//    SharedPreferences sharedPreferences= getSharedPreferences(“data”, Context .MODE_PRIVATE);
//    String userId=sharedPreferences.getString(“name”,"");
//
//    删除指定数据
//editor.remove(“name”);
//editor.commit();或者editor.apply();
//
//    清空数据
//editor.clear();
//editor.commit();
}
