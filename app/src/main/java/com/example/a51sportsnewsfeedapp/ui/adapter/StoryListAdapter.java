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

public class StoryListAdapter extends RecyclerView.Adapter<StoryListAdapter.StoryViewHolder> {

    public interface OnStoryClickListener {
        void onStoryClick(Story story);
    }

    private final OnStoryClickListener onStoryClickListener;
    private final List<Story> items = new ArrayList<>();

    public StoryListAdapter(OnStoryClickListener onStoryClickListener) {
        this.onStoryClickListener = onStoryClickListener;
    }

    public void submitList(List<Story> stories) {
        items.clear();
        items.addAll(stories);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story_list, parent, false);
        return new StoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryViewHolder holder, int position) {
        Story story = items.get(position);
        holder.title.setText(story.getTitle());
        holder.description.setText(story.getDescription());
        holder.category.setText(holder.itemView.getContext().getString(R.string.category_label, story.getCategory()));
        holder.image.setImageResource(story.getImageResId());
        holder.itemView.setOnClickListener(v -> onStoryClickListener.onStoryClick(story));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StoryViewHolder extends RecyclerView.ViewHolder {

        private final ImageView image;
        private final TextView title;
        private final TextView description;
        private final TextView category;

        StoryViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.story_image);
            title = itemView.findViewById(R.id.story_title);
            description = itemView.findViewById(R.id.story_description);
            category = itemView.findViewById(R.id.story_category);
        }
    }
}

