package test;

import endpoint.PlaylistEndpoint;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payload.PlaylistRequest;

public class PlaylistTest extends BaseTest {

    private String userId = "31vh22uspzcjobngl44qrxhvfam4"; // replace with real user id

    @Test
    public void createPlaylistTest() {
        PlaylistRequest request = new PlaylistRequest("Test Playlist", "Created via API", false);
        Response response = PlaylistEndpoint.createPlaylist(userId, request);
        Assert.assertEquals(response.statusCode(), 201);
        System.out.println("Playlist created: " + response.asString());
    }

    @Test
    public void getPlaylistTest() {
        String playlistId = "your_existing_playlist_id"; // replace with valid one
        Response response = PlaylistEndpoint.getPlaylist(playlistId);
        Assert.assertEquals(response.statusCode(), 200);
        System.out.println("Playlist details: " + response.asString());
    }
}
