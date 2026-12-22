package ru.nsu.skovalev4.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ElementsTest {
    @Test
    void formatsText() {
        Text text = new Text("Java");
        assertEquals("Java", text.toString());
        assertEquals("**Java**", new Text.Bold("Java").toString());
        assertEquals("*Java*", new Text.Italic("Java").toString());
        assertEquals("~~Java~~", new Text.Strikethrough("Java").toString());
        assertEquals("`Java`", new Text.Code("Java").toString());
        assertNotEquals(text, new Text.Bold("Java"));
        assertThrows(NullPointerException.class, () -> new Text(null));
    }

    @Test
    void combinesTextFormatting() {
        Text boldItalic = new Text.Bold(new Text.Italic("Java"));
        assertEquals("***Java***", boldItalic.toString());
        assertEquals("***Java***", new Text.Italic(new Text.Bold("Java")).toString());
        assertEquals("~~***Java***~~", new Text.Strikethrough(boldItalic).toString());
    }

    @Test
    void checksHeadingLevels() {
        Text title = new Text.Bold("Title");
        Heading heading = new Heading(1, title);
        assertEquals("# **Title**", heading.toString());
        assertEquals("###### **Title**", new Heading(6, title).toString());
        assertNotEquals(heading, new Heading(2, title));
        assertNotEquals(heading, new Heading(1, new Text("Title")));
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, title));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, title));
    }

    @Test
    void checksImageTextAndUrl() {
        Image image = new Image("Cat", "cat.png");
        assertEquals("![Cat](cat.png)", image.toString());
        assertEquals("![](cat.png)", new Image("", "cat.png").toString());
        assertNotEquals(image, new Image("Cat", "other.png"));
        assertNotEquals(image, new Image("Kitten", "cat.png"));
        assertThrows(NullPointerException.class, () -> new Image(null, "cat.png"));
        assertThrows(NullPointerException.class, () -> new Image("Cat", null));
    }

    @Test
    void escapesBracketsAndBackslashesInAlt() {
        assertEquals("![Cat \\[1\\]](cat.png)", new Image("Cat [1]", "cat.png").toString());
        assertEquals("![Cat \\]](cat.png)", new Image("Cat ]", "cat.png").toString());
        assertEquals("![A\\\\B\\[](cat.png)", new Image("A\\B[", "cat.png").toString());
    }

    @Test
    void quotesEachLine() {
        Quote quote = new Quote(new Text("A\n\nB"));
        assertEquals("> A\n> \n> B", quote.toString());
        assertEquals("> > **A**", new Quote(new Quote(new Text.Bold("A"))).toString());
        assertNotEquals(quote, new Quote(new Text("A")));
        assertThrows(NullPointerException.class, () -> new Quote(null));
    }

    @Test
    void comparesElementsByContent() {
        Text first = new Text("Java");
        Text second = new Text("Java");
        checkEquality(first, second);
        checkEquality(new Heading(2, first), new Heading(2, second));
        checkEquality(new Image("Cat", "cat.png"), new Image("Cat", "cat.png"));
        checkEquality(new Quote(first), new Quote(second));
        checkEquality(new MarkdownList.Builder().addItem(first).build(),
            new MarkdownList.Builder().addItem(second).build());
        checkEquality(new Table.Builder().addRow("Name").build(),
            new Table.Builder().withAlignments(Table.ALIGN_LEFT).addRow("Name").build());
    }

    private void checkEquality(Element first, Element second) {
        assertTrue(first.equals(first));
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, first.toString());
    }
}
