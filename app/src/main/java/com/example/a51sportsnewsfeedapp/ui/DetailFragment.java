package com.example.a51sportsnewsfeedapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a51sportsnewsfeedapp.R;
import com.example.a51sportsnewsfeedapp.data.BookmarkStore;
import com.example.a51sportsnewsfeedapp.data.StoryRepository;
import com.example.a51sportsnewsfeedapp.model.Story;
import com.example.a51sportsnewsfeedapp.ui.adapter.StoryListAdapter;

public class DetailFragment extends Fragment {

    private static final String ARG_STORY_ID = "arg_story_id";

    private String storyId;
    private StoryRepository storyRepository;
    private BookmarkStore bookmarkStore;

    public DetailFragment() {
    }

    public static DetailFragment newInstance(String storyId) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STORY_ID, storyId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            storyId = getArguments().getString(ARG_STORY_ID);
        }
        storyRepository = StoryRepository.getInstance();
        bookmarkStore = new BookmarkStore(requireContext());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Story story = storyRepository.getStoryById(storyId);
        if (story == null) {
            return;
        }

        ImageView imageView = view.findViewById(R.id.detail_image);
        TextView titleView = view.findViewById(R.id.detail_title);
        TextView descriptionView = view.findViewById(R.id.detail_description);
        Button bookmarkButton = view.findViewById(R.id.bookmark_button);

        imageView.setImageResource(story.getImageResId());
        titleView.setText(story.getTitle());
        descriptionView.setText(story.getDescription());

        updateBookmarkButton(bookmarkButton, story.getId());
        bookmarkButton.setOnClickListener(v -> {
            bookmarkStore.toggleBookmark(story.getId());
            updateBookmarkButton(bookmarkButton, story.getId());
        });

        RecyclerView relatedRecyclerView = view.findViewById(R.id.related_recycler_view);
        relatedRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        StoryListAdapter relatedAdapter = new StoryListAdapter(clickedStory ->
                ((MainNavigator) requireActivity()).openDetail(clickedStory.getId())
        );
        relatedRecyclerView.setAdapter(relatedAdapter);
        relatedAdapter.submitList(storyRepository.getRelatedStories(story.getId()));
    }

    private void updateBookmarkButton(Button bookmarkButton, String currentStoryId) {
        if (bookmarkStore.isBookmarked(currentStoryId)) {
            bookmarkButton.setText(R.string.bookmarked);
        } else {
            bookmarkButton.setText(R.string.bookmark);
        }
    }
}

