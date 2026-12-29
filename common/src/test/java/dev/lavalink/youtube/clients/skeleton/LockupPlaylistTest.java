package dev.lavalink.youtube.clients.skeleton;

import com.sedmelluq.discord.lavaplayer.tools.JsonBrowser;
import com.sedmelluq.discord.lavaplayer.tools.Units;
import com.sedmelluq.discord.lavaplayer.track.AudioTrack;
import dev.lavalink.youtube.YoutubeAudioSourceManager;
import dev.lavalink.youtube.clients.Web;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LockupPlaylistTest {
    // Trimmed from an actual WEB playlist response of 2026-12-29.
    private static final String ITEMS = "[" + item("kPa7bsKwL-c", "4:13") + "," + item("aaaaaaaaaaa", "LIVE") + "," +
        "{\"continuationItemViewModel\":{\"continuationCommand\":{\"innertubeCommand\":{\"continuationCommand\":{\"token\":\"next\"}}}}}]";

    private static String item(String id, String badge) {
        return "{\"lockupViewModel\":{\"contentId\":\"" + id + "\"," +
            "\"contentImage\":{\"thumbnailViewModel\":{\"overlays\":[{\"thumbnailBottomOverlayViewModel\":{\"badges\":[" +
            "{\"thumbnailBadgeViewModel\":{\"text\":\"" + badge + "\"}}]}},{\"thumbnailHoverOverlayToggleActionsViewModel\":{}}]}}," +
            "\"metadata\":{\"lockupMetadataViewModel\":{\"title\":{\"content\":\"Die With A Smile\"}," +
            "\"metadata\":{\"contentMetadataViewModel\":{\"metadataRows\":[" +
            "{\"metadataParts\":[{\"text\":{\"content\":\"Lady Gaga\"}}]},{\"metadataParts\":[{\"text\":{\"content\":\"2B views\"}}]}]}}}}}}";
    }

    @Test
    void readsAuthorLengthAndNextPage() throws IOException {
        NonMusicClient client = new Web();
        JsonBrowser items = JsonBrowser.parse(ITEMS);
        List<AudioTrack> tracks = new ArrayList<>();
        client.extractPlaylistTracks(items, tracks, new YoutubeAudioSourceManager());

        assertEquals(2, tracks.size());
        assertEquals("Lady Gaga", tracks.get(0).getInfo().author);
        assertEquals("Die With A Smile", tracks.get(0).getInfo().title);
        assertEquals(253_000, tracks.get(0).getInfo().length);
        assertEquals(Units.DURATION_MS_UNKNOWN, tracks.get(1).getInfo().length);
        assertEquals("next", client.extractPlaylistContinuationToken(items));
    }
}
