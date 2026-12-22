package ru.nsu.skovalev4.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a Markdown table with a heading and aligned columns.
 */
public class Table extends Element {
    private final List<List<String>> rows;
    private final List<Alignment> alignments;

    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;
    public static final Alignment ALIGN_MIDDLE = Alignment.MIDDLE;

    /**
     * Specifies how to align the contents of a column.
     */
    public enum Alignment {
        LEFT,
        RIGHT,
        MIDDLE
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        return (this.rows.equals(((Table) obj).rows))
            && this.alignments.equals(((Table) obj).alignments);
    }

    /**
     * Returns the heading, alignment separator and data rows.
     *
     * @return table in Markdown format
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(formatRow(rows.get(0)));
        result.append("\n");
        result.append(formatSeparator());
        for (int i = 1; i < rows.size(); i++) {
            result.append("\n");
            result.append(formatRow(rows.get(i)));
        }

        return result.toString();
    }

    private String formatRow(List<String> row) {
        return "| " + String.join(" | ", row) + " |";
    }

    private String formatSeparator() {
        StringBuilder result = new StringBuilder();
        result.append("| ");
        int count = 0;
        for (Alignment alignment : alignments) {
            if (alignment == ALIGN_LEFT) {
                result.append("------");
            }
            if (alignment == ALIGN_RIGHT) {
                result.append("-----:");
            }
            if (alignment == ALIGN_MIDDLE) {
                result.append(":----:");
            }
            count++;
            if (count == alignments.size()) {
                result.append(" |");
            } else {
                result.append(" | ");
            }
        }
        return result.toString();
    }

    private Table(Builder builder) {
        this.rows = builder.rows.stream()
            .map(List::copyOf)
            .toList();
        List<Alignment> alignmentsTmp = new ArrayList<>(builder.alignments);
        while (alignmentsTmp.size() < this.rows.get(0).size()) {
            alignmentsTmp.add(ALIGN_LEFT);
        }
        this.alignments = List.copyOf(alignmentsTmp);
    }

    /**
     * Builds a Markdown table one row at a time.
     */
    public static class Builder {
        private final List<List<String>> rows = new ArrayList<>();
        private List<Alignment> alignments = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Creates a table builder without a row limit.
         */
        public Builder() {
        }

        /**
         * Sets column alignments from left to right.
         * Columns without a specified alignment use left alignment.
         *
         * @param alignments column alignments
         * @return this builder
         * @throws NullPointerException if the array or any alignment is null
         */
        public Builder withAlignments(Alignment... alignments) {
            this.alignments = List.of(alignments);
            return this;
        }

        /**
         * Sets the maximum number of data rows, excluding the heading.
         * The builder checks the limit when building the table.
         *
         * @param limit maximum number of data rows
         * @return this builder
         * @throws IllegalArgumentException if the limit is negative
         */
        public Builder withRowLimit(int limit) {
            if (limit < 0) {
                throw new IllegalArgumentException("limit can't be negative");
            }
            this.rowLimit = limit;
            return this;
        }

        /**
         * Adds a row using the string representation of each cell.
         * The first row forms the heading and sets the number of columns.
         *
         * @param cells values in the row
         * @return this builder
         * @throws IllegalArgumentException if the row is empty or has the wrong number of cells
         * @throws NullPointerException if the array or any cell is null
         */
        public Builder addRow(Object... cells) {
            if (cells.length == 0) {
                throw new IllegalArgumentException("No cells provided");
            }
            if (!rows.isEmpty() && rows.get(0).size() != cells.length) {
                throw new IllegalArgumentException("Number of cells must match the first row");
            }
            List<String> row = new ArrayList<>();
            for (Object cell : cells) {
                row.add(Objects.requireNonNull(cell).toString());
            }
            rows.add(row);
            return this;
        }

        /**
         * Creates a table with the current rows and column alignments.
         *
         * @return Markdown table
         * @throws IllegalStateException if the heading is missing, the row limit is exceeded
         *     or there are more alignments than columns
         */
        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("No heading provided");
            }
            if (rows.size() - 1 > rowLimit) {
                throw new IllegalStateException("Row limit exceeded");
            }
            if (alignments.size() > rows.get(0).size()) {
                throw new IllegalStateException("Too many alignments");
            }
            return new Table(this);
        }
    }
}
