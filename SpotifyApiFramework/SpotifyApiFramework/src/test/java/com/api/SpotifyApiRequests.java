package com.spotify.api;

import com.spotify.pojo.PlaylistPayload;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class SpotifyApiRequests {
    public static Response createPlaylist(String token, String userId, PlaylistPayload payload) {
        return given()
            .header("Authorization", "Bearer " + token)
            .contentType("application/json")
            .body(payload)
            .post(SpotifyApi.CREATE_PLAYLIST.replace("{user_id}", userId));
    }

    public static Response getPlaylist(String token, String playlistId) {
        return given()
            .header("Authorization", "Bearer " + token)
            .get(SpotifyApi.GET_PLAYLIST.replace("{playlist_id}", playlistId));
    }

    public static Response updatePlaylist(String token, String playlistId, PlaylistPayload payload) {
        return given()
            .header("Authorization", "Bearer " + token)
            .contentType("application/json")
            .body(payload)
            .put(SpotifyApi.UPDATE_PLAYLIST.replace("{playlist_id}", playlistId));
    }
}
