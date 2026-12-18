package ru.nsu.skovalev4.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MarkdownListTest {
    @Test
    void buildsListsWithDifferentMarkers() {
        MarkdownList.Builder builder = new MarkdownList.Builder();
        assertEquals("", builder.build().toString());
        builder.addItem(new Text("Java")).addItem(new Text.Bold("Python"));
        MarkdownList first = builder.build();
        MarkdownList second = builder.ordered().build();

        assertEquals("- Java\n- **Python**", first.toString());
        assertEquals("1. Java\n2. **Python**", second.toString());
        assertNotEquals(first, second);
        assertThrows(NullPointerException.class, () -> builder.addItem(null));
    }

    @Test
    void keepsItemsAfterBuilderChanges() {
        MarkdownList.Builder builder = new MarkdownList.Builder().addItem(new Text("Java"));
        MarkdownList first = builder.build();
        MarkdownList second = builder.addItem(new Text("Python")).build();

        assertNotEquals(first, second);
        assertEquals("- Java", first.toString());
    }
}
