package com.example.movie.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.example.movie.R;
import com.example.movie.bean.iqiyi.movie.Video;
import com.example.movie.bean.iqiyi.tabtag.Tags;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;


public class VideoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public List<Video> list;
    public OnItemClickListener onItemClickListener;
    public Context context;

    public VideoAdapter(Context context, List<Video> list) {
        this.list = list;
        this.context = context;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_video, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Video item = this.list.get(position);




        ViewHolder vh = (ViewHolder)holder;



        vh.tvName.setText(item.getTitle());
        vh.tvActor.setText(item.getActor());
        vh.tvLabel.setText(item.getScore());

//        helper.setText(R.id.tv_name, item.getTitle());
//        String label = item.getActor();
//        helper.setText(R.id.tv_label, label);
//        helper.setGone(R.id.tv_label, !TextUtils.isEmpty(label));
//        ImageUtils.loadImageWithGifThumbnail(helper.getView(R.id.iv_img).getContext(),
//                (ImageView) helper.getView(R.id.iv_img),
//                item.getContentPic());

        Glide.with(context).load(item.getPicture()).into(vh.ivImg);

        vh.ivImg.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
//                Glide.with(context).load(item.getPictureGift()).into(holders.ivImg);
                if( item.getPictureGift() !=null){


                //webp动图
                Transformation<Bitmap> transformation = new CenterInside();
                Glide.with(context)
                        .load(item.getPictureGift())//不是本地资源就改为url即可
                        .optionalTransform(transformation)
                        .optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(transformation))
                        .into(vh.ivImg);
            }
                return false;
            }
        });
        vh.ivImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText( holder.itemView.getContext(), " holder.ivImg.setOnClickListener", Toast.LENGTH_SHORT).show();
                if (onItemClickListener != null) {
                    onItemClickListener.OnClick(item);
                }
            }
        });

        vh.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText( context, " holder.itemView.setOnClickListener", Toast.LENGTH_SHORT).show();
                if (onItemClickListener != null) {
                    onItemClickListener.OnClick(item);
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    public void addData(List<Video> newData) {
        list.addAll(newData);
        notifyDataSetChanged();
    }

    public void setNewData(List<Video> newData) {
        list.clear();
        list.addAll(newData);
        notifyDataSetChanged();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
//        @BindView(R.id.llyt_root)
//        public LinearLayout llytRoot;
        @BindView(R.id.iv_img)
        public ImageView ivImg;
        @BindView(R.id.tv_label)
        public TextView tvLabel;
        @BindView(R.id.tv_name)
        public TextView tvName;

        @BindView(R.id.tv_actor)
        public TextView tvActor;




        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }


    public interface OnItemClickListener {
        void OnClick(Video video);
    }


//    public VideoAdapter(int layoutResId, List<Video> data) {
//        super(layoutResId, data);
//    }
//
//    @Override
//    protected void convertHeader(BaseViewHolder helper, Video item) {
////        helper.setText(R.id.tv_title, item.getTitle());
//    }
////    @Override
//////    protected void convertHeader(@NonNull BaseViewHolder baseViewHolder, @NonNull Data data) {
//////
//////    }
//    @Override
//    protected void convert(BaseViewHolder helper, Video item) {
////        helper.setText(R.id.tv_name, item.getTitle());
////        String actor = item.getActor();
////        if (!TextUtils.isEmpty(actor) && actor.contains(":")) {
////            actor = actor.substring(actor.indexOf(":") + 1);
////        }
////        helper.setText(R.id.tv_actor, actor);
////        String label = item.getTitle();
////        helper.setText(R.id.tv_label, label);
////        helper.setGone(R.id.tv_label, !TextUtils.isEmpty(label));
////        helper.setText(R.id.tv_score, item.getScore());
////        ImageUtils.loadImageWithGifThumbnail(helper.getView(R.id.iv_img).getContext(),
////                (ImageView) helper.getView(R.id.iv_img),
////                item.getPicture());
//
//
//
//        helper.setText(R.id.tv_name, item.getTitle());
//        String label = item.getActor();
//        helper.setText(R.id.tv_label, label);
//        helper.setGone(R.id.tv_label, !TextUtils.isEmpty(label));
////        ImageUtils.loadImageWithGifThumbnail(helper.getView(R.id.iv_img).getContext(),
////                (ImageView) helper.getView(R.id.iv_img),
////                item.getContentPic());
//
//        Glide.with(helper.getView(R.id.iv_img).getContext()).load(item.getPicture());
//        helper.getView(R.id.iv_img).setOnLongClickListener(new View.OnLongClickListener() {
//            @Override
//            public boolean onLongClick(View v) {
//                Glide.with(helper.getView(R.id.iv_img).getContext()).load(item.getPictureGift());
//                return false;
//            }
//        });
//    }
//
//    @Override
//    public void onBindViewHolder(BaseViewHolder holder, int position) {
////        AutoSize.autoConvertDensityOfGlobal((Activity) holder.itemView.getContext());
//        super.onBindViewHolder(holder, position);
//    }

//
}

