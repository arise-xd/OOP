package ru.nsu.skovalev4.markdown;

import java.util.Objects;

/**
 * Represents plain text in Markdown.
 */
public class Text extends Element {

    private final String text;

    /**
     * Creates a plain text element.
     *
     * @param text text of the element
     * @throws NullPointerException if the text is null
     */
    public Text(String text) {
        this.text = Objects.requireNonNull(text);
    }

    /**
     * Returns the text without formatting.
     *
     * @return original text
     */
    @Override
    public String toString() {
        return text;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        return this.text.equals(((Text) obj).text);
    }

    /**
     * Represents bold text in Markdown.
     */
    public static class Bold extends Text {

        /**
         * Creates a bold element.
         *
         * @param text text to format
         * @throws NullPointerException if the text is null
         */
        public Bold(String text) {
            super(text);
        }

        /**
         * Applies bold formatting to the given text element.
         *
         * @param text text element to format
         * @throws NullPointerException if the text is null
         */
        public Bold(Text text) {
            super(text.toString());
        }

        /**
         * Returns the text formatted as bold.
         *
         * @return bold text in Markdown format
         */
        @Override
        public String toString() {
            return "**" + super.toString() + "**";
        }

    }

    /**
     * Represents italic text in Markdown.
     */
    public static class Italic extends Text {

        /**
         * Creates an italic element.
         *
         * @param text text to format
         * @throws NullPointerException if the text is null
         */
        public Italic(String text) {
            super(text);
        }

        /**
         * Applies italic formatting to the given text element.
         *
         * @param text text element to format
         * @throws NullPointerException if the text is null
         */
        public Italic(Text text) {
            super(text.toString());
        }

        /**
         * Returns the text formatted as italic.
         *
         * @return italic text in Markdown format
         */
        @Override
        public String toString() {
            return "*" + super.toString() + "*";
        }

    }

    /**
     * Represents strikethrough text in Markdown.
     */
    public static class Strikethrough extends Text {

        /**
         * Creates a strikethrough element.
         *
         * @param text text to format
         * @throws NullPointerException if the text is null
         */
        public Strikethrough(String text) {
            super(text);
        }

        /**
         * Applies strikethrough formatting to the given text element.
         *
         * @param text text element to format
         * @throws NullPointerException if the text is null
         */
        public Strikethrough(Text text) {
            super(text.toString());
        }

        /**
         * Returns the text formatted as strikethrough.
         *
         * @return strikethrough text in Markdown format
         */
        @Override
        public String toString() {
            return "~~" + super.toString() + "~~";
        }

    }

    /**
     * Represents inline code in Markdown.
     */
    public static class Code extends Text {

        /**
         * Creates an inline code element.
         *
         * @param text text to format
         * @throws NullPointerException if the text is null
         */
        public Code(String text) {
            super(text);
        }

        /**
         * Returns the text formatted as inline code.
         *
         * @return inline code in Markdown format
         */
        @Override
        public String toString() {
            return "`" + super.toString() + "`";
        }

    }
}
