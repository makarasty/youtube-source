package dev.lavalink.youtube.clients;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ClientConfigTest {
    @Test
    void editingACopyLeavesTheOriginalAlone() {
        ClientConfig base = new ClientConfig().withClientName("WEB");
        ClientConfig copy = base.copy().withClientField("clientScreen", "EMBED");

        assertEquals("WEB", copy.getClientField("clientName"));
        assertEquals("EMBED", copy.getClientField("clientScreen"));
        assertNull(base.getClientField("clientScreen"));
    }
}
