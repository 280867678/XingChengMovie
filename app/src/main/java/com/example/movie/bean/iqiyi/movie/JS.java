package com.example.movie.bean.iqiyi.movie;

public class JS {
    private String title;
    private String url;
public JS(){}
    public JS(String title,String url){
    this.title=title;
    this.url=url;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
