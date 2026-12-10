package dev.codelens.parser;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JavaSourceParserTest {
    private final JavaSourceParser parser = new JavaSourceParser();
    @Test void extractsClassAndMethods() {
        var result = parser.parse("class Demo { public void start() { work(); } private void work() {} }");
        assertEquals("Demo", result.className());
        assertTrue(result.methods().stream().anyMatch(m -> m.name().equals("start")));
        assertTrue(result.methods().stream().anyMatch(m -> m.name().equals("work")));
    }
    @Test void identifiesInvokedMethods() {
        var result = parser.parse("class Demo { void first() { second(); } void second() {} void spare() {} }");
        assertTrue(result.methods().stream().filter(m -> m.name().equals("second")).findFirst().orElseThrow().called());
        assertFalse(result.methods().stream().filter(m -> m.name().equals("spare")).findFirst().orElseThrow().called());
    }
    @Test void ignoresCommentText() {
        var result = parser.parse("class Demo { // void ghost() {}\n void real() {} }");
        assertFalse(result.methods().stream().anyMatch(m -> m.name().equals("ghost")));
    }
    @Test void handlesSourceWithoutClass() {
        assertEquals("UnknownClass", parser.parse("void sample() {}").className());
    }
    @Test void returnsEmptyListsForEmptyInput() {
        var result = parser.parse("");
        assertTrue(result.methods().isEmpty());
        assertTrue(result.calls().isEmpty());
    }
    @Test void capturesLineNumbers() {
        var result = parser.parse("class Demo {\n void work() {}\n}");
        assertEquals(2, result.methods().get(0).lineNumber());
    }
}
