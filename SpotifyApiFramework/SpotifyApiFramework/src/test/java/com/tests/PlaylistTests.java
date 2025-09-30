package com.spotify.tests;

import com.spotify.api.SpotifyApiRequests;
import com.spotify.pojo.PlaylistPayload;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;

public class PlaylistTests {

    String token = "your_access_token"; // Ideally fetched dynamically
    String userId = "user_id_here";

    @Test
    public void testCreatePlaylist() {
        PlaylistPayload payload = new PlaylistPayload("My Playlist", "Test playlist", true);
        Response response = SpotifyApiRequests.createPlaylist(token, userId, payload);
        Assert.assertEquals(response.statusCode(), 201);
    }

    @Test
    public void testGetPlaylist() {
        String playlistId = "playlist_id_here";
        Response response = SpotifyApiRequests.getPlaylist(token, playlistId);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test
    public void testUpdatePlaylist() {
        String playlistId = "playlist_id_here";
        PlaylistPayload payload = new PlaylistPayload("Updated Playlist", "Updated description", false);
        Response response = SpotifyApiRequests.updatePlaylist(token, playlistId, payload);
        Assert.assertEquals(response.statusCode(), 200);
    }
}
