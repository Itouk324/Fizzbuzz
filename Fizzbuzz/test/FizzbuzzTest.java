import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzbuzzTest {


    @Test
    @DisplayName("Multiple de 3")
    void Multiple3() {
        assertEquals("Fizz", Fizzbuzz.fizzbuzz(6));
    }

    @Test
    @DisplayName("Multiple de 5")
    void Multiple5() {
        assertEquals("Buzz", Fizzbuzz.fizzbuzz(10));
    }

    @Test
    @DisplayName("Multiple de 3 et 5")
    void Multiple3et5() {
        assertEquals("Fizz Buzz", Fizzbuzz.fizzbuzz(15));
    }

    @Test
    @DisplayName("Aucun multiple, juste nombre")
    void PasUnMultiple() {
        assertEquals("17", Fizzbuzz.fizzbuzz(17));
    }
}
