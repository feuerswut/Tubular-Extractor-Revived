package org.schabi.newpipe.extractor.returnyoutubedislike;

import com.grack.nanojson.JsonObject;
import com.grack.nanojson.JsonParser;
import com.grack.nanojson.JsonParserException;

import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.exceptions.ReCaptchaException;
import org.schabi.newpipe.extractor.stream.StreamInfo;

import java.io.IOException;

public final class ReturnYouTubeDislikeExtractorHelper {

    private ReturnYouTubeDislikeExtractorHelper() {
    }

    @SuppressWarnings("CheckStyle")
    public static ReturnYouTubeDislikeInfo getInfo(
            final StreamInfo streamInfo,
            final ReturnYouTubeDislikeApiSettings apiSettings) {
        if (!streamInfo.getUrl().startsWith("https://www.youtube.com")
                || apiSettings.apiUrl == null
                || apiSettings.apiUrl.isEmpty()) {
            return null;
        }

        final String path = "votes?videoId=" + streamInfo.getId();

        JsonObject response = null;

        // Try the caching proxy first (if configured), then the regular API.
        if (apiSettings.proxyApiUrl != null && !apiSettings.proxyApiUrl.isEmpty()) {
            response = fetch(apiSettings.proxyApiUrl + path);
        }
        if (response == null) {
            response = fetch(apiSettings.apiUrl + path);
        }

        if (response == null) {
            return null;
        }

        final int likes = response.getInt("likes", 0);
        final int dislikes = response.getInt("dislikes", 0);
        final double rating = response.getDouble("rating", 0);
        final int viewCount = response.getInt("viewCount", 0);
        final boolean deleted = response.getBoolean("deleted", false);

        return new ReturnYouTubeDislikeInfo(likes, dislikes, rating, viewCount, deleted);
    }

    private static JsonObject fetch(final String url) {
        try {
            final org.schabi.newpipe.extractor.downloader.Response res =
                    NewPipe.getDownloader().get(url);
            if (res.responseCode() != 200) {
                return null;
            }
            return JsonParser.object().from(res.responseBody());
        } catch (ReCaptchaException | IOException | JsonParserException | RuntimeException e) {
            return null;
        }
    }
}
