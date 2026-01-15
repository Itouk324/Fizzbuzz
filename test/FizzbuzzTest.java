import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzbuzzTest {

    static String fizzbuzz(String test) {
        return "";
    }

    @Test
    @DisplayName("Multiple de 3")
    void Multiple3() {
        assertEquals("Fizz", FizzbuzzTest.fizzbuzz("Fizz"));
    }

    @Test
    @DisplayName("Multiple de 5")
    void Multiple5() {
        assertEquals("Buzz", FizzbuzzTest.fizzbuzz("Buzz"));
    }

    @Test
    @DisplayName("Multiple de 3 et 5")
    void Multiple3et5() {
        assertEquals("Fizz Buzz", FizzbuzzTest.fizzbuzz("Fizz Buzz"));
    }

    @Test
    @DisplayName("Aucun multiple, juste nombre")
    void PasUnMultiple() {
        assertEquals("17", FizzbuzzTest.fizzbuzz("17"));
    }
}
