package dev.lavalink.youtube.plugin;

import org.junit.jupiter.api.Test;

import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class YoutubeOauthConfigTest {
    @Test
    void flatRefreshTokenBelongsToTheTvClient() {
        YoutubeOauthConfig config = new YoutubeOauthConfig();
        config.setRefreshToken("");
        assertNull(config.getTv());

        config.setRefreshToken("token");
        assertEquals(singletonList("token"), config.getTv());
        assertNull(config.getVr());
    }
}
