package com.example.musicplayer;

public class Playlist {

    private final String[] titles = {
            "Title",
            "Title",
            "Title"
    };
    private final String[] artists = {
            "Artist",
            "Artist",
            "Artist"
    };
    private final int[] durations = {
            190,
            145,
            210
    };

    public int size() {
        return titles.length;
    }

    public String getTitle(int index) {
        return titles[index];
    }

    public String getArtist(int index) {
        return artists[index];
    }

    public int getDuration(int index) {
        return durations[index];
    }

    public int nextIndex(int index) {
        int next = index + 1;
        if (next >= titles.length) {
            return 0;
        }
        return next;
    }

    public int prevIndex(int index) {
        int prev = index - 1;
        if (prev < 0) {
            return titles.length - 1;
        }
        return prev;
    }
}
