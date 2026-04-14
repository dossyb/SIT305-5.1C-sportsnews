package com.example.a51sportsnewsfeedapp.data;

import com.example.a51sportsnewsfeedapp.R;
import com.example.a51sportsnewsfeedapp.model.Story;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class StoryRepository {

    private static StoryRepository instance;
    private final List<Story> stories;

    private StoryRepository() {
        this.stories = seedStories();
    }

    public static StoryRepository getInstance() {
        if (instance == null) {
            instance = new StoryRepository();
        }
        return instance;
    }

    public List<Story> getFeaturedStories() {
        List<Story> featured = new ArrayList<>();
        for (Story story : stories) {
            if (story.isFeatured()) {
                featured.add(story);
            }
        }
        return featured;
    }

    public List<Story> getLatestStories(String categoryFilter) {
        List<Story> latest = new ArrayList<>();
        for (Story story : stories) {
            if (!story.isFeatured() && matchesCategory(story, categoryFilter)) {
                latest.add(story);
            }
        }
        return latest;
    }

    public Story getStoryById(String id) {
        for (Story story : stories) {
            if (story.getId().equals(id)) {
                return story;
            }
        }
        return null;
    }

    public List<Story> getRelatedStories(String storyId) {
        Story current = getStoryById(storyId);
        List<Story> related = new ArrayList<>();
        if (current == null) {
            return related;
        }

        for (Story story : stories) {
            if (!story.getId().equals(current.getId())
                    && story.getCategory().equalsIgnoreCase(current.getCategory())) {
                related.add(story);
                if (related.size() == 5) {
                    break;
                }
            }
        }

        return related;
    }

    public List<String> getCategories() {
        Set<String> categories = new LinkedHashSet<>();
        for (Story story : stories) {
            categories.add(story.getCategory());
        }
        return new ArrayList<>(categories);
    }

    public List<Story> getStoriesByIds(List<String> ids) {
        List<Story> results = new ArrayList<>();
        for (String id : ids) {
            Story story = getStoryById(id);
            if (story != null) {
                results.add(story);
            }
        }
        return results;
    }

    private boolean matchesCategory(Story story, String categoryFilter) {
        if (categoryFilter == null || categoryFilter.isEmpty()) {
            return true;
        }
        return story.getCategory().toLowerCase(Locale.ROOT)
                .equals(categoryFilter.toLowerCase(Locale.ROOT));
    }

    private List<Story> seedStories() {
        List<Story> seeded = new ArrayList<>();

        seeded.add(new Story("s1", "Verschoor Disqualified, Maiden F1 Win Snatched Away", "F1 rookie Richard Verschoor faces heartbreak after crossing the finish line first at the Dutch Grand Prix and seemingly attaining his first Grand Prix victory for McLaren, only to receive a technical disqualification from the stewards three hours after the podium ceremony.", "Formula 1", R.drawable.f1_verschoor, true));
        seeded.add(new Story("s2", "Melbourne Stars Miraculously Win First BBL Title", "In a stunning display at the MCG, the Melbourne Stars have won their first Big Bash title after a collapse by their opponents the Renegades. Spectators described it as a 'race to the bottom'.", "Cricket", R.drawable.cricket_stars, true));
        seeded.add(new Story("s3", "Littler Rages After Having ID Checked", "World Darts Champion Luke Littler, age 19, has posted a lengthy rant on X after being checked for ID at his local bottleshop for the first time in his life. 'I've been coming here for five years now and never have I been disrespected like this', Littler said in one of the thread's 136 posts.", "Darts", R.drawable.darts_littler, true));

        seeded.add(new Story("s4", "Ferrari Finally Fires Strategy Team", "After years of strategic blunders and driver depression, Scuderia Ferrari Team Principal Fred Vasseur announced today the entire strategy team had been laid off and replaced by AI.", "Formula 1", R.drawable.f1_ferrari, false));
        seeded.add(new Story("s5", "Merlo Selected For Ashes Squad", "In a shock move, Cricket Australia selectors have given struggling Victorian cricket player Jono Merlo the call up to the upcoming Ashes squad. Steve Smith was spotted fidgeting in response to this news.", "Cricket", R.drawable.cricket_merlo, false));
        seeded.add(new Story("s6", "Alonso Eyes Third Championship At Age 50", "Two-time world champion Fernando Alonso is optimistic of his chances at finally winning his third title after recently celebrating his 50th birthday, though critics question whether his transfer to Haas will make that goal realistic.", "Formula 1", R.drawable.f1_alonso, false));
        seeded.add(new Story("s7", "Vitality Wins Eighth Consecutive CS2 Major", "In a dominant 3-0, Vitality have squashed the resurgent FaZe Clan at IEM Krakow.", "eSports", R.drawable.esports_vitality, false));
        seeded.add(new Story("s8", "Brendon Julian Receives 'Golden Power Surge' Award", "Legendary commentator Brendon Julian, affectionately known as BJ, has been presented with a golden replica of the famous Power Surge button in recognition of his achievements in commentary for the Big Bash League.", "Cricket", R.drawable.cricket_bj, false));
        seeded.add(new Story("s9", "Beirut Grand Prix Announced For 2030", "Yet another street circuit in the Middle East has been added to the F1 calendar, an announcement met with widespread derision by fans.", "Formula 1", R.drawable.f1_beirut, false));

        return seeded;
    }
}

