/*
 * AiContentLabel.java is part of NewPipe Extractor.
 *
 * NewPipe Extractor is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * NewPipe Extractor is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with NewPipe Extractor.  If not, see <https://www.gnu.org/licenses/>.
 */
package org.schabi.newpipe.extractor.stream;

/**
 * Platform-provided disclosure that a stream contains AI-generated or otherwise
 * "altered or synthetic" content (e.g. YouTube's "How this was made" section).
 *
 * <p>This is only what the platform itself shows; it is not a detection.</p>
 */
public enum AiContentLabel {
    /**
     * The service does not expose such a label, or it could not be determined.
     */
    UNKNOWN,

    /**
     * The service supports such labels and none was shown for this stream.
     */
    NOT_LABELED,

    /**
     * The platform shows an "altered or synthetic content" / "made with AI" label.
     */
    ALTERED_OR_SYNTHETIC
}
