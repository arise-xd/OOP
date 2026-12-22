package ru.nsu.skovalev4.markdown;

import java.util.Objects;

/**
 * Represents an image in Markdown.
 */
public class Image extends Element {

    private final String alt;
    private final String url;

    /**
     * Creates an image with the given alternative text and location.
     *
     * @param alt alternative text for the image
     * @param url path or URL of the image
     * @throws NullPointerException if the alternative text or URL is null
     */
    public Image(String alt, String url) {
        this.alt = Objects.requireNonNull(alt);
        this.url = Objects.requireNonNull(url);
    }

    /**
     * Returns the image in Markdown format.
     *
     * @return Markdown image with the alternative text and URL
     */
    @Override
    public String toString() {
        String escapedAlt = alt.replace("\\", "\\\\")
            .replace("[", "\\[")
            .replace("]", "\\]");
        return "![" + escapedAlt + "](" + url + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(alt, url);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return this.url.equals(((Image) obj).url) && this.alt.equals(((Image) obj).alt);
    }
}
