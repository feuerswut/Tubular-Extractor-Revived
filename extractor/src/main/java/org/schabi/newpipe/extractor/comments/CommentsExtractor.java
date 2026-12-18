package org.schabi.newpipe.extractor.comments;

import org.schabi.newpipe.extractor.ListExtractor;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.linkhandler.ListLinkHandler;

import javax.annotation.Nonnull;

public abstract class CommentsExtractor extends ListExtractor<CommentsInfoItem> {
    private static volatile boolean sortNewestFirst = false;

    /**
     * Sets whether comments are requested newest first instead of top comments first.
     * Only used by services that support sorting (YouTube); read when the first page is fetched.
     *
     * @param newestFirst true for newest first, false for top comments
     */
    public static void setSortNewestFirst(final boolean newestFirst) {
        sortNewestFirst = newestFirst;
    }

    public static boolean isSortNewestFirst() {
        return sortNewestFirst;
    }


    public CommentsExtractor(final StreamingService service, final ListLinkHandler uiHandler) {
        super(service, uiHandler);
    }

    /**
     * @apiNote Warning: This method is experimental and may get removed in a future release.
     * @return <code>true</code> if the comments are disabled otherwise <code>false</code> (default)
     */
    public boolean isCommentsDisabled() throws ExtractionException {
        return false;
    }

    /**
     * @apiNote Warning: This method is experimental and may get removed in a future release.
     * @return <code>true</code> if the comments source is a live chat
     * otherwise <code>false</code> (default)
     */
    public boolean isLiveChat() throws ExtractionException {
        return false;
    }

    /**
     * @apiNote Warning: This method is experimental and may get removed in a future release.
     * Configures this extractor to fetch live chat messages using the given continuation.
     */
    public void setLiveChatContinuation(final String continuation) {
        // no-op by default
    }

    /**
     * @return the total number of comments
     */
    public int getCommentsCount() throws ExtractionException {
        return -1;
    }

    @Nonnull
    @Override
    public String getName() throws ParsingException {
        return "Comments";
    }
}
