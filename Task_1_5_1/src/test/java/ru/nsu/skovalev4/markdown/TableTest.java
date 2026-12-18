package ru.nsu.skovalev4.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TableTest {
    @Test
    void formatsRowsAndAlignsColumns() {
        Table table = new Table.Builder()
            .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_MIDDLE)
            .addRow("Index", "Name", "Score")
            .addRow(1, "Mister", new Text.Bold("8"))
            .addRow(2, "Miss", 5)
            .build();

        String expected = "| Index | Name | Score |\n"
            + "| -----: | :----: | ------ |\n"
            + "| 1 | Mister | **8** |\n"
            + "| 2 | Miss | 5 |";
        assertEquals(expected, table.toString());
    }

    @Test
    void countsOnlyDataRows() {
        Table.Builder builder = new Table.Builder().addRow("Name").withRowLimit(0);
        Table heading = builder.build();
        builder.addRow("Mister");
        assertThrows(IllegalStateException.class, builder::build);

        Table table = builder.withRowLimit(1).build();
        assertEquals("| Name |\n| ------ |", heading.toString());
        assertNotEquals(heading, table);
        assertNotEquals(table, builder.withAlignments(Table.ALIGN_RIGHT).build());
        assertEquals("| Name |\n| ------ |\n| Mister |", table.toString());
    }

    @Test
    void rejectsInvalidRowsAndSettings() {
        Table.Builder builder = new Table.Builder();
        assertThrows(IllegalStateException.class, builder::build);
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(-1));
        assertThrows(IllegalArgumentException.class, () -> builder.addRow());

        builder.addRow("Name", "Score");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow("Mister"));
        assertThrows(NullPointerException.class, () -> builder.addRow("Mister", null));
        builder.withAlignments(Table.ALIGN_LEFT, Table.ALIGN_RIGHT, Table.ALIGN_MIDDLE);
        assertThrows(IllegalStateException.class, builder::build);
    }
}
