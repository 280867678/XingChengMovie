package com.example.movie.utils;

import java.util.ArrayList;
import java.util.List;

public class SourceList {
    private  List<String> ApiList = new ArrayList<>();

    public List<String> getApiList() {
        return ApiList;
    }

    public void setApiList(List<String> apiList) {
        ApiList = apiList;
    }

    public  SourceList() {
        ApiList.add("https://www.nxflv.com/?url=");
        ApiList.add("https://okjx.cc/?url=");
        ApiList.add("https://jx.xiaolangyun.com/?url=");
        ApiList.add("https://z1.m1907.top/?jx=");
        ApiList.add("https://jx.aidouer.net/?url=");
        ApiList.add("https://vip.bljiex.com/?v=");
        ApiList.add("https://api.jiexi.la/?url=");
        ApiList.add("https://www.playm3u8.cn/jiexi.php?url=");
        ApiList.add("https://jx.4kdv.com/?url=");
        ApiList.add("https://api.okjx.cc:3389/jx.php?url=");
        ApiList.add("https://jx.xmflv.com/?url=");
        ApiList.add("https://jx.m3u8.pw/?url=");
        ApiList.add("https://jx.we-vip.com/?url=");
        ApiList.add("https//line1.favnow.com/?uid=89&token=mui&v=");
        ApiList.add("https://jx.t7g.cn/?url=");
    }
}
