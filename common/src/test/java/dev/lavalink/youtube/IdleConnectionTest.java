package dev.lavalink.youtube;

import com.sedmelluq.discord.lavaplayer.tools.io.HttpInterface;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IdleConnectionTest {
    @Test
    void closesAConnectionNobodyUsedForAMinute() throws Exception {
        YoutubeAudioSourceManager source = new YoutubeAudioSourceManager();

        try (ServerSocket server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress());
             HttpInterface http = source.getHttpInterfaceManager().getInterface()) {
            HttpGet request = new HttpGet("http://127.0.0.1:" + server.getLocalPort() + "/");
            Thread client = new Thread(() -> {
                try (CloseableHttpResponse response = http.execute(request)) {
                    EntityUtils.consume(response.getEntity());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
            client.start();

            try (Socket socket = server.accept()) {
                InputStream in = socket.getInputStream();
                in.read(new byte[8192]);
                socket.getOutputStream().write("HTTP/1.1 200 OK\r\nContent-Length: 2\r\n\r\nok".getBytes(StandardCharsets.US_ASCII));
                client.join();

                socket.setSoTimeout(70_000);
                assertEquals(-1, in.read(), "the client must hang up first");
            }
        } finally {
            source.shutdown();
        }
    }
}
