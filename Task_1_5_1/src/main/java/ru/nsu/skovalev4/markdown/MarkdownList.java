package ru.nsu.skovalev4.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents an ordered or unordered Markdown list.
 */
public class MarkdownList extends Element {

    private final boolean ordered;
    private final List<Element> items;

    private MarkdownList(Builder builder) {
        this.ordered = builder.ordered;
        this.items = List.copyOf(builder.items);
    }

    /**
     * Returns the list with numbered items or dash markers.
     *
     * @return list in Markdown format or an empty string if the list is empty
     */
    @Override
    public String toString() {
        if (items.isEmpty()) {
            return "";
        } else if (ordered) {
            StringBuilder result = new StringBuilder();
            int count = 1;
            for (Element item : items) {
                result.append(
                    String.valueOf(count)
                        + ". "
                        + item.toString()
                );
                if (count != items.size()) {
                    result.append("\n");
                }
                count++;
            }
            return result.toString();
        } else {
            StringBuilder result = new StringBuilder();
            int count = 1;
            for (Element item : items) {
                result.append(
                    "- "
                        + item.toString()
                );
                if (count != items.size()) {
                    result.append("\n");
                }
                count++;
            }
            return result.toString();
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(ordered, items);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return (this.ordered == ((MarkdownList) obj).ordered)
            && this.items.equals(((MarkdownList) obj).items);
    }

    /**
     * Builds a Markdown list one item at a time.
     */
    public static class Builder {
        private boolean ordered;
        private final List<Element> items = new ArrayList<>();

        /**
         * Creates a builder for an empty unordered list.
         */
        public Builder() {
        }

        /**
         * Numbers the list items starting at one.
         *
         * @return this builder
         */
        public Builder ordered() {
            ordered = true;
            return this;
        }

        /**
         * Adds an element to the end of the list.
         *
         * @param item element to add
         * @return this builder
         * @throws NullPointerException if the item is null
         */
        public Builder addItem(Element item) {
            items.add(Objects.requireNonNull(item));
            return this;
        }

        /**
         * Creates a list with the current items and numbering.
         *
         * @return Markdown list
         */
        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }
}
