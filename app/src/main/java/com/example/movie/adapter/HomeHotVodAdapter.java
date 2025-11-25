package com.example.movie.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.movie.R;
import com.example.movie.bean.tvbox.Movie;

import java.util.ArrayList;

public class HomeHotVodAdapter extends BaseQuickAdapter<Movie.Video, BaseViewHolder> {

    public HomeHotVodAdapter() {
        super(R.layout.item_user_hot_vod, new ArrayList<>());
    }

    @Override
    protected void convert(BaseViewHolder helper, Movie.Video item) {
        TextView tvRate = helper.getView(R.id.tvNote);
        if (item.note == null || item.note.isEmpty()) {
            tvRate.setVisibility(View.GONE);
        } else {
            tvRate.setText(item.note);
            tvRate.setVisibility(View.VISIBLE);
        }
        helper.setText(R.id.tvName, item.name);
        ImageView ivThumb = helper.getView(R.id.ivThumb);

        //由于部分电视机使用glide报错
        if (!TextUtils.isEmpty(item.pic)) {
            Glide.with(ivThumb.getContext()).load(item.pic).into(ivThumb);
//            Picasso.get()
//                    .load(DefaultConfig.checkReplaceProxy(item.pic)).into(ivThumb);
//                    .transform(new RoundTransformation(MD5.string2MD5(item.pic + "position=" + helper.getLayoutPosition()))
//                            .centerCorp(true)
//                            .override(AutoSizeUtils.mm2px(mContext, 300), AutoSizeUtils.mm2px(mContext, 400))
//                            .roundRadius(AutoSizeUtils.mm2px(mContext, 10), RoundTransformation.RoundType.ALL))
//                    .placeholder(R.drawable.img_loading_placeholder)
//                    .error(R.drawable.img_loading_placeholder)

        } else {
            ivThumb.setImageResource(R.drawable.img_loading_placeholder);
        }
    }
}
