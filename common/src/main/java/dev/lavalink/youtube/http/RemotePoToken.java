package dev.lavalink.youtube.http;

import com.grack.nanojson.JsonWriter;
import com.sedmelluq.discord.lavaplayer.tools.DataFormatTools;
import com.sedmelluq.discord.lavaplayer.tools.JsonBrowser;
import com.sedmelluq.discord.lavaplayer.tools.io.HttpClientTools;
import com.sedmelluq.discord.lavaplayer.tools.io.HttpInterface;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;

/**
 * Asks a bgutil-ytdlp-pot-provider for poTokens. YouTube cuts a WEB SABR stream after about 60 seconds
 * unless its requests carry a token minted for that very video.
 */
public class RemotePoToken {
    private final String url;
    private final String password;

    /**
     * @param url The full address of the endpoint, e.g. http://127.0.0.1:4416/get_pot
     * @param password Sent as the Authorization header, if set.
     */
    public RemotePoToken(@NotNull String url, @Nullable String password) {
        this.url = url;
        this.password = password;
    }

    @NotNull
    public String fetch(@NotNull HttpInterface httpInterface, @NotNull String videoId) throws IOException {
        HttpPost request = new HttpPost(url);
        request.setEntity(new StringEntity(
            JsonWriter.string().object().value("content_binding", videoId).end().done(),
            ContentType.APPLICATION_JSON
        ));

        if (!DataFormatTools.isNullOrEmpty(password)) {
            request.setHeader("Authorization", password);
        }

        try (CloseableHttpResponse response = httpInterface.execute(request)) {
            HttpClientTools.assertSuccessWithContent(response, "remote poToken");
            String token = JsonBrowser.parse(response.getEntity().getContent()).get("poToken").text();

            if (DataFormatTools.isNullOrEmpty(token)) {
                throw new IOException("Remote poToken service did not return a poToken.");
            }

            return token;
        }
    }
}
