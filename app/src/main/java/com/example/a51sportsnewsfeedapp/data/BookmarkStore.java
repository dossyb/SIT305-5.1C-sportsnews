package com.example.a51sportsnewsfeedapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class BookmarkStore {

    private static final String PREF_NAME = "instasports_bookmarks";
    private static final String KEY_BOOKMARK_IDS = "bookmark_ids";

    private final SharedPreferences sharedPreferences;

    public BookmarkStore(Context context) {
        sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isBookmarked(String storyId) {
        return getIdSet().contains(storyId);
    }

    public void toggleBookmark(String storyId) {
        Set<String> ids = new LinkedHashSet<>(getIdSet());
        if (ids.contains(storyId)) {
            ids.remove(storyId);
        } else {
            ids.add(storyId);
        }
        sharedPreferences.edit().putStringSet(KEY_BOOKMARK_IDS, ids).apply();
    }

    public List<String> getBookmarkedStoryIds() {
        return new ArrayList<>(getIdSet());
    }

    private Set<String> getIdSet() {
        return new LinkedHashSet<>(sharedPreferences.getStringSet(KEY_BOOKMARK_IDS, new LinkedHashSet<>()));
    }
}

