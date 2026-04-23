import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class IdentifierTest {

    static Identifier id;
    static String td;

    @BeforeAll
    static void setUpTest() {
        id = new Identifier();
        td = "";
    }

    @Test
    void testCt01_validSingleLetter() {
        td = "a";
        assertTrue(id.validateIdentifier(td));
    }

    @Test
    void testCt02_validIdentifierWithLettersAndNumbers() {
        td = "Ab12";
        assertTrue(id.validateIdentifier(td));
    }

    @Test
    void testCt03_invalidStartsWithNumber() {
        td = "1abc";
        assertFalse(id.validateIdentifier(td));
    }

    @Test
    void testCt04_invalidContainsSpecialChar() {
        td = "a@";
        assertFalse(id.validateIdentifier(td));
    }

    @Test
    void testCt05_invalidTooLong() {
        td = "abcdef";
        assertFalse(id.validateIdentifier(td));
    }

    @Test
    void testCt06_validLengthLimit() {
        td = "abcde";
        assertTrue(id.validateIdentifier(td));
    }

    @Test
    void testCt07_emptyStringThrowsException() {
        assertThrows(StringIndexOutOfBoundsException.class, () -> {
            id.validateIdentifier("");
        });
    }
}
