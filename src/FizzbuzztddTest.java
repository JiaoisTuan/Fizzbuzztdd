import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzbuzztddTest {

    @Test
    void testFizz() {
        assertEquals("Fizz", Fizzbuzztdd.translate(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", Fizzbuzztdd.translate(5));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", Fizzbuzztdd.translate(15));
    }

    @Test
    void testContains3() {
        assertEquals("Fizz", Fizzbuzztdd.translate(13));
    }

    @Test
    void testContains5() {
        assertEquals("Buzz", Fizzbuzztdd.translate(52));
    }

    @Test
    void testNormalNumber() {
        assertEquals("hai", Fizzbuzztdd.translate(2));
    }

    @Test
    void testTwoDigits() {
        assertEquals("hai sáu", Fizzbuzztdd.translate(26));
    }
}