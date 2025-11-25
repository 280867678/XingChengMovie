/**
 * Copyright 2023 bejson.com
 */
package com.example.movie.bean.iqiyi.tabtag;

import java.io.Serializable;
import java.util.List;

/**
 * Auto-generated: 2023-03-28 20:13:11
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
public class Tags implements Serializable {

    private String group;
    private List<Tags> tags;
    private String text;
    private String alias;
    private String query_param;
    private String tag_param;
    private String query_value;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getQuery_param() {
        return query_param;
    }

    public void setQuery_param(String query_param) {
        this.query_param = query_param;
    }

    public String getTag_param() {
        return tag_param;
    }

    public void setTag_param(String tag_param) {
        this.tag_param = tag_param;
    }

    public String getQuery_value() {
        return query_value;
    }

    public void setQuery_value(String query_value) {
        this.query_value = query_value;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    private boolean selected;


    public void setGroup(String group) {
        this.group = group;
    }

    public String getGroup() {
        return group;
    }

    public void setTags(List<Tags> tags) {
        this.tags = tags;
    }

    public List<Tags> getTags() {
        return tags;
    }

}