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
public class IQiYiTabTag implements Serializable {

    private int code;
    private List<Data> data;
    public void setCode(int code) {
         this.code = code;
     }
     public int getCode() {
         return code;
     }

    public void setData(List<Data> data) {
         this.data = data;
     }
     public List<Data> getData() {
         return data;
     }

}