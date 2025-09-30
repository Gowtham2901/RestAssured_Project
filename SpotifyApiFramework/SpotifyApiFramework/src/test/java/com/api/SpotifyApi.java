package com.spotify.api;

public class SpotifyApi {
    public static final String BASE_URL = "https://api.spotify.com/v1";
    public static final String GET_PLAYLIST = BASE_URL + "/playlists/{playlist_id}";
    public static final String CREATE_PLAYLIST = BASE_URL + "/users/{user_id}/playlists";
    public static final String UPDATE_PLAYLIST = BASE_URL + "/playlists/{playlist_id}";
}
