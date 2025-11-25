package com.example.movie.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movie.R;
import com.example.movie.bean.iqiyi.movie.Video;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class EpisodeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public boolean isSelecd;
    public String link="";

    public OnItemClickListener onItemClickListener;
    public Activity activity;
    public List<Video> videoList = new ArrayList();
    public int mix = 0;
    public int max = 0;

    /* loaded from: classes2.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_episode)
        public TextView tvEpisode;

        public ViewHolder(EpisodeAdapter episodeAdapter, View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }




    /* loaded from: classes2.dex */
    public interface OnItemClickListener {
        void OnItemClick(Video video, List<Video> list, int i);
    }



    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
//        public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//        public final /* synthetic */ Video Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Video video, int i) {
//            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = video;
//            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
//        }
//
//        @Override // android.view.View.OnClickListener
//        public void onClick(View view) {
////            EpisodeAdapter episodeAdapter = EpisodeAdapter.this;
////            OnItemClickListener wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter.onItemClickListener;
//            if (onItemClickListener != null) {
//                onItemClickListener.OnItemClick(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, videoList, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
////                EpisodeAdapter episodeAdapter2 = EpisodeAdapter.this;
//                if (isSelecd) {
//                    return;
//                }
//                link = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLink();
////                EpisodeAdapter episodeAdapter3 = EpisodeAdapter.this;
////                episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                notifyDataSetChanged();
//            }
//        }
//    }

    public EpisodeAdapter(Activity activity, List<Video> list, boolean z) {
        this.link = "";
        this.activity = activity;
        this.isSelecd = z;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.videoList.clear();
        this.videoList.addAll(list);
        this.link = list.get(0).getLink();
    }

    public EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        if (i >= 0 && i < getItemCount()) {
            this.link = this.videoList.get(i).getLink();
            notifyDataSetChanged();
        }
        return this;
    }

    public EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<Video> list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            this.videoList.clear();
        } else {
            if (TextUtils.isEmpty(this.link)) {
                this.link = list.get(0).getLink();
            }
            this.videoList.clear();
            this.videoList.addAll(list);
        }
        if (i2 != -1) {
            this.max = i2;
        }
        this.mix = i;
        notifyDataSetChanged();
        return this;
    }
    public final EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<Video> list) {


        if (!list.isEmpty()) {
            this.videoList.clear();
            this.videoList.addAll(list);
//            if (this.CJ < this.videoList.size()) {
//                this.Df = this.videoList.get(this.CJ);
//            }

        }
        notifyDataSetChanged();
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Video> list = this.videoList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") int i) {
        TextView textView;
        int i2;
        Video video = this.videoList.get(i);
        ((ViewHolder) viewHolder).tvEpisode.setText(video.getOrder());
//        viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(video, i));
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onItemClickListener != null) {
                    onItemClickListener.OnItemClick(video, videoList, i);
//                EpisodeAdapter episodeAdapter2 = EpisodeAdapter.this;
                    if (isSelecd) {
                        return;
                    }
                    link = video.getLink();
//                EpisodeAdapter episodeAdapter3 = EpisodeAdapter.this;
//                episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    notifyDataSetChanged();
                }
            }
        });

        if ( !TextUtils.isEmpty(video.getLink()) ) {
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            if (this.isSelecd) {
                textView = viewHolder2.tvEpisode;
                i2 = R.drawable.bg_episode_frame_sel_player;
            } else {
                viewHolder2.tvEpisode.setTextColor(ContextCompat.getColor(this.activity, R.color.green));
                textView = viewHolder2.tvEpisode;
                i2 = R.drawable.bg_episode_frame_sel;
            }
        } else {
            ViewHolder viewHolder3 = (ViewHolder) viewHolder;
            if (this.isSelecd) {
                textView = viewHolder3.tvEpisode;
                i2 = R.drawable.bg_episode_frame_nor_player;
            } else {
                viewHolder3.tvEpisode.setTextColor(ContextCompat.getColor(this.activity, R.color.text_black));
                textView = viewHolder3.tvEpisode;
                i2 = R.drawable.bg_episode_frame_nor;
            }
        }
        textView.setBackgroundResource(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater from;
        int i2;
        if (this.isSelecd) {
            from = LayoutInflater.from(viewGroup.getContext());
            i2 = R.layout.item_episode_player;
        } else {
            from = LayoutInflater.from(viewGroup.getContext());
            i2 = R.layout.item_episode;
        }
        return new ViewHolder(this, from.inflate(i2, viewGroup, false));
    }
}

