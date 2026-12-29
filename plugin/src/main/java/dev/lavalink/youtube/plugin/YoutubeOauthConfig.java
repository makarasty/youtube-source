package dev.lavalink.youtube.plugin;

import dev.lavalink.youtube.oauth.OauthClient;

import java.util.ArrayList;
import java.util.List;

public class YoutubeOauthConfig {
    private boolean enabled = true;
    private OauthClient initialize;
    private int maxConsecutiveRefreshFailCount = -1; // never drop a token; 0 would drop it on the first failed refresh
    private boolean randomRotation;
    private List<String> tv;
    private List<String> vr;

    public boolean getEnabled() {
        return enabled;
    }

    public OauthClient getInitialize() {
        return initialize;
    }

    public int getMaxConsecutiveRefreshFailCount() {
        return maxConsecutiveRefreshFailCount;
    }

    public boolean getRandomRotation() {
        return randomRotation;
    }

    public List<String> getTv() {
        return tv;
    }

    public List<String> getVr() {
        return vr;
    }

    // Before 2.0 `enabled` and `refreshToken` sat directly under `oauth`, and the token meant the TV client.
    // They still bind, so an application.yml written for 1.x keeps its sign-in.
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setRefreshToken(String refreshToken) {
        if (refreshToken.isEmpty()) {
            return;
        }

        if (tv == null) {
            tv = new ArrayList<>();
        }

        tv.add(refreshToken);
    }

    public void setInitialize(OauthClient initialize) {
        this.initialize = initialize;
    }

    public void setMaxConsecutiveRefreshFailCount(int maxConsecutiveRefreshFailCount) {
        this.maxConsecutiveRefreshFailCount = maxConsecutiveRefreshFailCount;
    }

    public void setRandomRotation(boolean randomRotation) {
        this.randomRotation = randomRotation;
    }

    public void setTv(List<String> tv) {
        this.tv = tv;
    }

    public void setVr(List<String> vr) {
        this.vr = vr;
    }
}
