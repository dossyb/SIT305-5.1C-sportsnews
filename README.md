# Instasports

The **Instasports** app is a single-activity Android sports news feed application built in Java, demonstrating RecyclerView-based layouts and fragment navigation in a mobile news experience. It showcases featured stories and latest sports news on the home screen, lets users open a detailed view of each story, supports filtering by sport category, and includes local bookmarking so favourite stories can be revisited later. The app currently contains hardcoded dummy content with satirical stories relating to Formula 1, Cricket, Darts and eSports.

## Features
### Single-Activity Fragment Navigation
- Uses single activity architecture with fragment-based navigation
- Home screen, detail view, and bookmarks screen all run within MainActivity
- Fragment transactions used instead of multiple activities
- Bottom navigation bar for switching between Home and Bookmarks

### Sports News Feed Layout
- Horizontal RecyclerView for featured stories
- Vertical RecyclerView for latest sports news articles
- Card-based presentation to match the wireframe design
- Cards designed to work with custom sourced images

### Detail View Experience
- Large banner image at the top of the detail screen
- Full title and description for the selected news item
- Vertical RecyclerView of related stories at the bottom
- Tapping on related stories opens their own detail view

### Category Filtering
- Search/filter dropdown for sport categories
- Categories include Formula 1, Cricket, Darts, and eSports
- Filter dynamically updates the latest new list
- Full feed restored using "All Categories" option

### Bookmarks & Local Storage
- Bookmark button the detail screen for each story
- Favourite stories saved locally using SharedPreferences
- Bookmarks fragment displays stored stories later
- Empty message shown when no stories are bookmarked
