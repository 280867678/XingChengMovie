package com.example.movie.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movie.R;
import com.example.movie.bean.iqiyi.tabtag.Tags;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;


public class MovieTagListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Tags> tagsListAll = new ArrayList();
    public List<Tags> tagsList;
    public TagsListOnClickListener tagsListOnClickListener;
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category_movie_list, parent, false);
        ViewHolderCategory viewHolder = new ViewHolderCategory(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        tagsList=tagsListAll.get(position).getTags();
    }

    @Override
    public int getItemCount() {
        return tagsListAll.size();
    }
//    public boolean Wwwwwwwwwwwwwwwwwww;
//    public boolean Wwwwwwwwwwwwwwwwwwww;
//    public boolean Wwwwwwwwwwwwwwwwwwwww;
//    public GenreParcel Wwwwwwwwwwwwwwwwwwwwww;
//    public GenreParcel Wwwwwwwwwwwwwwwwwwwwwww;
//    public Tags tags;
    public Tags histtoryTags;
//    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwww;
//    public CategoryMovieAdapter Wwwwwwwwwwwwwwwwwwwwwwwwww;
//    public CategoryMovieAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwww;
//    public CategoryMovieAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
//    public Wwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Context context;
//    public List<VideoParcel> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new ArrayList();
//    public int Wwwwwwwwwwwwwwwwww = 0;
//    public String Wwwwwwwwwwwwwwwww = Constants.CP_NONE;
//
//
//
//
//    /* loaded from: classes2.dex */
    public class ViewHolderCategory extends RecyclerView.ViewHolder {
        @BindView(R.id.llyt_root)
        public LinearLayout llytRoot;
        @BindView(R.id.rv_type)
        public RecyclerView rvType;


        public ViewHolderCategory(View view) {
            super(view);
            ButterKnife.bind(this, view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
            linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
//                    GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size());
//        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
//            @Override
//            public int getSpanSize(int position) {
//                return  1;
//            }
//        });
            this.rvType.setLayoutManager(linearLayoutManager);
            CategoryMovieAdapter categoryMovieAdapter = new CategoryMovieAdapter(view.getContext(), tagsList);
//            categoryMovieAdapter.tagsOnClickListener = new TagsOnClickListener() {
//                @Override
//                public void OnClick(Tags genreParcel) {
//                    MovieTagListAdapter movieTvAnimArtListAdapter = MovieTagListAdapter.this;
//                    tags = genreParcel;
//                    TagsListOnClickListener wwwwwwwwwwwwwwwwwwwwwwwwwwww = movieTvAnimArtListAdapter.tagsListOnClickListener;
//                    if (wwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                        ((FirstFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) wwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genreParcel, movieTvAnimArtListAdapter.tagsList);
//                    }
//                }
//            };
            categoryMovieAdapter.setTagsOnClickListener(new TagsOnClickListener() {
                @Override
                public void OnClick(Tags genreParcel) {
//                    MovieTagListAdapter movieTvAnimArtListAdapter = MovieTagListAdapter.this;
//                    tags = genreParcel;
//                    TagsListOnClickListener wwwwwwwwwwwwwwwwwwwwwwwwwwww = movieTvAnimArtListAdapter.tagsListOnClickListener;
                    if (tagsListOnClickListener != null) {
                        tagsListOnClickListener.OnClick(genreParcel);
//                        ((FirstFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) wwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genreParcel, movieTvAnimArtListAdapter.tagsList);
                    }
                }
            });

            rvType.setAdapter(categoryMovieAdapter);
        }
    }

    public void setTagsListOnClickListener(TagsListOnClickListener tagsListOnClickListener){
        this.tagsListOnClickListener=tagsListOnClickListener;
    }

    /* loaded from: classes2.dex */
    public interface TagsListOnClickListener {
        void OnClick(Tags genreParcel);
    }

    /* loaded from: classes2.dex */
//    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//    }

    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements hp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        public final /* synthetic */ RecyclerView.ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView.ViewHolder viewHolder) {
//            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = viewHolder;
//        }
//
//        @Override // me.tvspark.hp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.hp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwww = MovieTagListAdapter.this.Wwwwwwwwwwwwwwwwwwwwwwwww;
//            if (wwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment.this, ((ViewHolder) this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).ivGallery.getWidth(), ((ViewHolder) this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).ivGallery.getHeight());
//            }
//        }
//    }
//
//    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
//        public final /* synthetic */ VideoParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoParcel videoParcel) {
//            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = videoParcel;
//        }
//
//        @Override // android.view.View.OnClickListener
//        public void onClick(View view) {
//            IntentUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MovieTagListAdapter.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, "", this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLink(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getTitle(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getCoverUrl());
//        }
//    }
//
//    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.adapter.CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel) {
//            MovieTagListAdapter movieTvAnimArtListAdapter = MovieTagListAdapter.this;
//            movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwww = genreParcel;
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwww = movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            if (wwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                ((CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) wwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwww, movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwww, genreParcel);
//            }
//        }
//    }
//
//    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.adapter.CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel) {
//            MovieTagListAdapter movieTvAnimArtListAdapter = MovieTagListAdapter.this;
//            movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwww = genreParcel;
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwww = movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            if (wwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                ((CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) wwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwww, genreParcel, movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwww);
//            }
//        }
//    }

    /* loaded from: classes2.dex */
//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.adapter.CategoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tags genreParcel) {
//            MovieTagListAdapter movieTvAnimArtListAdapter = MovieTagListAdapter.this;
//            movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwww = genreParcel;
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwww = movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            if (wwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                ((CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) wwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(genreParcel, movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwww, movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwww);
//            }
//        }
//    }

    public MovieTagListAdapter( Context context, List<Tags> list) {
        this.context = context;

        if (list == null || list.isEmpty()) {
            return;
        }
        this.tagsListAll.clear();
        this.tagsListAll.addAll(list);

    }
































    public interface TagsOnClickListener {
        void OnClick(Tags genreParcel);
    }

    public class CategoryMovieAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public List<Tags> listTag;
        public int index = 0;
        public TagsOnClickListener tagsOnClickListener;
        public Context mContext;

        public void setTagsOnClickListener(TagsOnClickListener tagsOnClickListener){
            this.tagsOnClickListener=tagsOnClickListener;
        }

        /* loaded from: classes2.dex */
        public class ViewHolder extends RecyclerView.ViewHolder {
            @BindView(R.id.tv_category)
            public TextView tvCategory;

            public ViewHolder(View view) {
                super(view);
                ButterKnife.bind(this, view);
            }
        }


        /* loaded from: classes2.dex */


        /* loaded from: classes2.dex */
//        public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
//            public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
//                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
//            }
//
//            @Override // android.view.View.OnClickListener
//            public void onClick(View view) {
//                CategoryMovieAdapter categoryMovieAdapter = CategoryMovieAdapter.this;
//                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = categoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                if (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(categoryMovieAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww));
//                    CategoryMovieAdapter categoryMovieAdapter2 = CategoryMovieAdapter.this;
//                    categoryMovieAdapter2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                    categoryMovieAdapter2.notifyDataSetChanged();
//                }
//            }
//        }

        public CategoryMovieAdapter(Context context, List<Tags> list) {
            listTag = new ArrayList();
            mContext = context;
            listTag = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
//            List<GenreParcel> list = listTag;
//            if (list == null) {
//                return 0;
//            }
            return listTag==null ? 0:listTag.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") int i) {

//            TextView textView2;
//            int i2;

                TextView textView = ((ViewHolder) viewHolder).tvCategory;

            textView.setText(listTag.get(i).getText());
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//                    TagsOnClickListener wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    if (tagsOnClickListener != null) {
                        tagsOnClickListener.OnClick(listTag.get(i));

                        index = i;
                        notifyDataSetChanged();
                    }
                }
            });
//            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            if (index == i) {
                textView.setTextColor(ContextCompat.getColor(mContext, R.color.colorPrimary));
//                textView2 = viewHolder2.tvCategory;
//                i2 = R.drawable.shape_bg_category;
                textView.setBackgroundResource(R.drawable.shape_bg_category);
            } else {
                textView.setTextColor(ContextCompat.getColor(mContext, R.color.text_black4));
//                textView2 = viewHolder2.tvCategory;
//                i2 = R.drawable.shape_trans;
                textView.setBackgroundResource(R.drawable.shape_trans);
            }
//            textView.setBackgroundResource(i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_category, viewGroup, false);
            ViewHolder viewHolder = new ViewHolder(view);
            return viewHolder;
        }
    }

}
