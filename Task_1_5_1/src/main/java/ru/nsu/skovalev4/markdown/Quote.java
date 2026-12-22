package ru.nsu.skovalev4.markdown;

import java.util.Objects;

/**
 * Represents a block quote in Markdown.
 */
public class Quote extends Element {
    private final Element content;

    /**
     * Creates a block quote containing the given element.
     *
     * @param content element to quote
     * @throws NullPointerException if the content is null
     */
    public Quote(Element content) {
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Adds a quote marker at the beginning of each line.
     *
     * @return block quote in Markdown format
     */
    @Override
    public String toString() {
        return "> " + content.toString().replace("\n", "\n> ");
    }

    @Override
    public int hashCode() {
        return content.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return this.content.equals(((Quote) obj).content);
    }
}
