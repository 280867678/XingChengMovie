package com.example.movie.bean.iqiyi.movie;


import com.chad.library.adapter.base.entity.SectionEntity;

import java.io.Serializable;
import java.util.List;

/**
 * @author Mita
 * @date 2018/10/12
 * @Description
 */
public class Video implements Serializable, SectionEntity {

    private int type;
    private int titleImg;
    private String title;
    private String actor;
    private String picture;
    private String pictureGift;
    private String showDate;
    private String albumId;
    private List<JS> jsList;
    private String score;
    private String link;
    private String name;
    private String source;
    private String order;

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public List<JS> getJsList() {
        return jsList;
    }

    public void setJsList(List<JS> jsList) {
        this.jsList = jsList;
    }

    /**
     * 影片信息
     */
    private String description;
    /**
     * 影片信息
     */
    public String getDescription() {
        return description;
    }
    /**
     * 影片信息
     */
    public void setDescription(String description) {
        this.description = description;
    }

    public String getAlbumId() {
        return albumId;
    }

    public void setAlbumId(String albumId) {
        this.albumId = albumId;
    }

    public String getShowDate() {
        return showDate;
    }

    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }

    public String getPictureGift() {
        return pictureGift;
    }

    public void setPictureGift(String pictureGift) {
        this.pictureGift = pictureGift;
    }





    public String getTitle() {
        return title;
    }

    public Video setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getLink() {
        return link;
    }

    public Video setLink(String link) {
        this.link = link;
        return this;
    }

    public String getActor() {
        return actor;
    }

    public Video setActor(String actor) {
        this.actor = actor;
        return this;
    }

    public String getPicture() {
        return picture;
    }

    public Video setPicture(String picture) {
        this.picture = picture;
        return this;
    }

    public String getScore() {
        return score;
    }

    public Video setScore(String score) {
        this.score = score;
        return this;
    }

    public String getName() {
        return name;
    }

    public Video setName(String name) {
        this.name = name;
        return this;
    }

    public int getTitleImg() {
        return titleImg;
    }

    public Video setTitleImg(int titleImg) {
        this.titleImg = titleImg;
        return this;
    }

    public String getSource() {
        return source;
    }

    public Video setSource(String source) {
        this.source = source;
        return this;
    }



    public int getType() {
        return type;
    }

    public Video setType(int type) {
        this.type = type;
        return this;
    }

    //必须重写的方法，开发工具会提示你的
    @Override
    public int getItemType() {
        return type;
    }
    @Override
    public boolean isHeader() {
        return false;
    }
}
