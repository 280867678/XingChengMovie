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
public class Data implements Serializable {

    private int channelId;
    private String channemName;
    private List<Tags> tags;
    private Pingback pingback;
    public void setChannelId(int channelId) {
         this.channelId = channelId;
     }
     public int getChannelId() {
         return channelId;
     }

    public void setChannemName(String channemName) {
         this.channemName = channemName;
     }
     public String getChannemName() {
         return channemName;
     }

    public void setTags(List<Tags> tags) {
         this.tags = tags;
     }
     public List<Tags> getTags() {
         return tags;
     }

    public void setPingback(Pingback pingback) {
         this.pingback = pingback;
     }
     public Pingback getPingback() {
         return pingback;
     }

}