package ru.nsu.skovalev4.markdown;

import java.util.Objects;

/**
 * Represents a Markdown heading.
 */
public class Heading extends Element {

    private final int level;
    private final Text text;

    /**
     * Creates a heading with the given level and text.
     *
     * @param level heading level from 1 to 6
     * @param text heading text
     * @throws IllegalArgumentException if the level is outside the range from 1 to 6
     * @throws NullPointerException if the text is null
     */
    public Heading(int level, Text text) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("This level of heading doesn't exist");
        }

        this.level = level;
        this.text = Objects.requireNonNull(text);
    }

    /**
     * Returns the heading with one hash sign per level.
     *
     * @return heading in Markdown format
     */
    @Override
    public String toString() {
        return "#".repeat(level) + " " + text.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, text);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return this.text.equals(((Heading) obj).text) && this.level == ((Heading) obj).level;
    }
}
