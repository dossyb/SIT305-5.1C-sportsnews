package com.example.a51sportsnewsfeedapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a51sportsnewsfeedapp.R;
import com.example.a51sportsnewsfeedapp.data.StoryRepository;
import com.example.a51sportsnewsfeedapp.model.Story;
import com.example.a51sportsnewsfeedapp.ui.adapter.FeaturedStoryAdapter;
import com.example.a51sportsnewsfeedapp.ui.adapter.StoryListAdapter;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private StoryRepository storyRepository;
    private MainNavigator navigator;
    private StoryListAdapter latestAdapter;
    private String selectedCategory = "";
    private List<String> filterCategories = new ArrayList<>();

    public HomeFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        storyRepository = StoryRepository.getInstance();
        navigator = (MainNavigator) requireActivity();

        RecyclerView featuredRecyclerView = view.findViewById(R.id.featured_recycler_view);
        featuredRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false));

        FeaturedStoryAdapter featuredAdapter = new FeaturedStoryAdapter(this::openStory);
        featuredRecyclerView.setAdapter(featuredAdapter);
        featuredAdapter.submitList(storyRepository.getFeaturedStories());

        RecyclerView latestRecyclerView = view.findViewById(R.id.latest_recycler_view);
        latestRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        latestAdapter = new StoryListAdapter(this::openStory);
        latestRecyclerView.setAdapter(latestAdapter);

        setupCategoryFilter(view);
        refreshLatestStories();
    }

    private void setupCategoryFilter(@NonNull View view) {
        MaterialAutoCompleteTextView categoryFilterView = view.findViewById(R.id.category_filter_view);
        filterCategories = new ArrayList<>();
        filterCategories.add(getString(R.string.all_categories));
        filterCategories.addAll(storyRepository.getCategories());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, filterCategories);
        categoryFilterView.setAdapter(adapter);
        categoryFilterView.setText(getString(R.string.all_categories), false);
        categoryFilterView.setThreshold(0);
        categoryFilterView.setOnClickListener(v -> categoryFilterView.showDropDown());
        categoryFilterView.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                categoryFilterView.showDropDown();
            }
        });
        categoryFilterView.setOnItemClickListener((parent, itemView, position, id) -> applyCategorySelection(position, categoryFilterView));
    }

    private void applyCategorySelection(int position, @NonNull MaterialAutoCompleteTextView categoryFilterView) {
        String selected = filterCategories.get(position);
        selectedCategory = selected.equals(getString(R.string.all_categories)) ? "" : selected;
        categoryFilterView.setText(selected, false);
        refreshLatestStories();
    }

    private void refreshLatestStories() {
        latestAdapter.submitList(storyRepository.getLatestStories(selectedCategory));
    }

    private void openStory(Story story) {
        navigator.openDetail(story.getId());
    }
}

