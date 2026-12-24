package dev.lavalink.youtube.plugin;

public class YoutubeOauthConfig {
    private boolean enabled = false;
    private YoutubeOauthClientsConfig tv;
    private YoutubeOauthClientsConfig vr;

    public boolean getEnabled() {
        return enabled;
    }

    public YoutubeOauthClientsConfig getTv() {
        return tv;
    }

    public YoutubeOauthClientsConfig getVr() {
        return vr;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setTv(YoutubeOauthClientsConfig tv) {
        this.tv = tv;
    }

    public void setVr(YoutubeOauthClientsConfig vr) {
        this.vr = vr;
    }

    // Before 2.0 these two keys sat directly under `oauth` and meant the TV client.
    // They still bind, so an application.yml written for 1.x keeps its token.
    public void setRefreshToken(String refreshToken) {
        tvOrNew().setRefreshToken(refreshToken);
    }

    public void setSkipInitialization(boolean skipInitialization) {
        tvOrNew().setSkipInitialization(skipInitialization);
    }

    private YoutubeOauthClientsConfig tvOrNew() {
        if (tv == null) {
            tv = new YoutubeOauthClientsConfig();
        }

        return tv;
    }
}
