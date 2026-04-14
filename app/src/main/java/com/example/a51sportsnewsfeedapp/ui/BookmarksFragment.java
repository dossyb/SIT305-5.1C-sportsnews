package com.example.a51sportsnewsfeedapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

import java.util.List;

public class BookmarksFragment extends Fragment {

    private StoryRepository storyRepository;
    private BookmarkStore bookmarkStore;
    private StoryListAdapter adapter;
    private TextView emptyText;

    public BookmarksFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookmarks, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        storyRepository = StoryRepository.getInstance();
        bookmarkStore = new BookmarkStore(requireContext());

        emptyText = view.findViewById(R.id.bookmarks_empty_view);

        RecyclerView recyclerView = view.findViewById(R.id.bookmarks_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new StoryListAdapter(story -> ((MainNavigator) requireActivity()).openDetail(story.getId()));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshBookmarks();
    }

    private void refreshBookmarks() {
        List<Story> bookmarkedStories = storyRepository.getStoriesByIds(bookmarkStore.getBookmarkedStoryIds());
        adapter.submitList(bookmarkedStories);
        emptyText.setVisibility(bookmarkedStories.isEmpty() ? View.VISIBLE : View.GONE);
    }
}

