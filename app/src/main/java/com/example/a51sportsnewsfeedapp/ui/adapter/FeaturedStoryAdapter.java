package com.example.a51sportsnewsfeedapp.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a51sportsnewsfeedapp.R;
import com.example.a51sportsnewsfeedapp.model.Story;

import java.util.ArrayList;
import java.util.List;

public class FeaturedStoryAdapter extends RecyclerView.Adapter<FeaturedStoryAdapter.FeaturedStoryViewHolder> {

    public interface OnStoryClickListener {
        void onStoryClick(Story story);
    }

    private final OnStoryClickListener onStoryClickListener;
    private final List<Story> items = new ArrayList<>();

    public FeaturedStoryAdapter(OnStoryClickListener onStoryClickListener) {
        this.onStoryClickListener = onStoryClickListener;
    }

    public void submitList(List<Story> stories) {
        items.clear();
        items.addAll(stories);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FeaturedStoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_featured_story, parent, false);
        return new FeaturedStoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeaturedStoryViewHolder holder, int position) {
        Story story = items.get(position);
        holder.title.setText(story.getTitle());
        holder.category.setText(holder.itemView.getContext().getString(R.string.category_label, story.getCategory()));
        holder.image.setImageResource(story.getImageResId());
        holder.itemView.setOnClickListener(v -> onStoryClickListener.onStoryClick(story));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class FeaturedStoryViewHolder extends RecyclerView.ViewHolder {

        private final ImageView image;
        private final TextView title;
        private final TextView category;

        FeaturedStoryViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.featured_image);
            title = itemView.findViewById(R.id.featured_title);
            category = itemView.findViewById(R.id.featured_category);
        }
    }
}

