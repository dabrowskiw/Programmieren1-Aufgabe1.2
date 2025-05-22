import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayUebungenTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    void printText() {
        ArrayUebungen.printText(new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'}, false);
        assertEquals("Hello world", outContent.toString());
    }

    @Test
    void printText_newline() {
        ArrayUebungen.printText(new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'}, true);
        assertEquals("Hello world" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void caesarEncode_char_validrange() {
        char c = ArrayUebungen.caesarEncode('b', 'a', 'z', 12);
        assertEquals('n', c);
        c = ArrayUebungen.caesarEncode('g', 'a', 'z', 50);
        assertEquals('e', c);
        c = ArrayUebungen.caesarEncode('c', 'a', 'z', 0);
        assertEquals('c', c);
        c = ArrayUebungen.caesarEncode('b', 'a', 'e', 10);
        assertEquals('b', c);
    }

    @Test
    void caesarEncode_char_invalidrange() {
        char c = ArrayUebungen.caesarEncode('b', 'A', 'Z', 12);
        assertEquals('b', c);
    }

    @Test
    void caesarEncode_array() {
        char[] c = new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'};
        char[] enc = ArrayUebungen.caesarEncode(c, 7);
        assertArrayEquals(new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'}, c);
        assertArrayEquals(new char[] {'O', 'l', 's', 's', 'v', '\'', 'd', 'v', 'y', 's', 'k'}, enc);
        char[] dec = ArrayUebungen.caesarEncode(enc, -7);
        assertArrayEquals(new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'}, dec);
    }

    @Test
    void bruteforceCaesar() {
        char[] ct = new char[] {'O', 'l', 's', 's', 'v', '\'', 'd', 'v', 'y', 's', 'k'} ;
        char[][] bf = ArrayUebungen.bruteforceCaesar(ct, 10);
        assertEquals(10, bf.length);
        assertArrayEquals(new char[] {'H', 'e', 'l', 'l', 'o', ' ', 'w', 'o', 'r', 'l', 'd'}, bf[7]);
    }

    @Test
    void doBruteforce() {
        char[] ct = new char[] {'O', 'l', 's', 's', 'v', '\'', 'd', 'v', 'y', 's', 'k'} ;
        ArrayUebungen.doBruteforce(ct, 10);
        assertEquals("0: Olssv'dvysk" + System.lineSeparator() +
                            "-1: Nkrru&cuxrj" + System.lineSeparator() +
                            "-2: Mjqqt%btwqi" + System.lineSeparator() +
                            "-3: Lipps$asvph" + System.lineSeparator() +
                            "-4: Khoor#zruog" + System.lineSeparator() +
                            "-5: Jgnnq\"yqtnf" + System.lineSeparator() +
                            "-6: Ifmmp!xpsme" + System.lineSeparator() +
                            "-7: Hello world" + System.lineSeparator() +
                            "-8: Gdkkn@vnqkc" + System.lineSeparator() +
                            "-9: Fcjjm?umpjb" + System.lineSeparator() +
                            "-10: Ebiil>tloia",
                    outContent.toString().strip());
    }
}