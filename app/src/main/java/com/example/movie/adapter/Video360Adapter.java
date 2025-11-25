package com.example.movie.adapter;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.movie.R;
import com.example.movie.bean.iqiyi.movie.Video;

import java.util.List;

public class Video360Adapter extends BaseQuickAdapter<Video, BaseViewHolder> {

    public OnItemClickListener itemClick;

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.itemClick = onItemClickListener;
    }
    public Video360Adapter(int layoutResId, List<Video> data) {
        super(layoutResId,data);
    }


    @Override
    protected void convert(BaseViewHolder helper, Video item) {
        helper.setText(R.id.tv_name, item.getTitle());
        String label = item.getActor();
        helper.setText(R.id.tv_label, label);

        helper.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (itemClick != null) {
                    itemClick.OnClick(item);
                }
            }
        });

        Glide.with(helper.getView(R.id.iv_img).getContext()).load(item.getPicture()).into((ImageView)helper.getView(R.id.iv_img));
        if (item.getPictureGift() != null) {
            helper.getView(R.id.iv_img).setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    Glide.with(helper.getView(R.id.iv_img).getContext()).load(item.getPictureGift()).into((ImageView) helper.getView(R.id.iv_img));
                    return false;
                }
            });
        }
    }

    @Override
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        super.onBindViewHolder(holder, position);
    }


    public interface OnItemClickListener {
        void OnClick(Video video);
    }

}
