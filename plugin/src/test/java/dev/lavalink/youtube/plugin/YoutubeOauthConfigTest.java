package dev.lavalink.youtube.plugin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class YoutubeOauthConfigTest {
    @Test
    void flatKeysConfigureTheTvClient() {
        YoutubeOauthConfig config = new YoutubeOauthConfig();
        config.setSkipInitialization(true);
        config.setRefreshToken("token");

        assertEquals("token", config.getTv().getRefreshToken());
        assertTrue(config.getTv().getSkipInitialization());
        assertNull(config.getVr());
    }
}
