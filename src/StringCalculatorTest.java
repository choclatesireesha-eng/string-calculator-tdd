import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StringCalculatorTest {

    @Test
    void testEmptyStringReturnsZero() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(0, calculator.add(""));
    }
    @Test
    void testSingleNumberReturnsValue() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(1, calculator.add("1"));
        assertEquals(5, calculator.add("5"));
    }
    @Test
    void testTwoNumbersCommaSeparated() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(3, calculator.add("1,2"));
        assertEquals(6, calculator.add("1,5"));
    }
    @Test
    void testMultipleNumbers() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(10, calculator.add("1,2,3,4"));
        assertEquals(15, calculator.add("5,5,5"));
    }

    @Test
    void testNewLineAsDelimiter() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(6, calculator.add("1\n2,3"));   // 1 + 2 + 3 = 6
        assertEquals(10, calculator.add("1\n2\n3,4")); // 1 + 2 + 3 + 4 = 10
    }
    @Test
    void testCustomDelimiter() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(3, calculator.add("//;\n1;2"));   // delimiter ;
        assertEquals(6, calculator.add("//|\n1|2|3"));  // delimiter |
        assertEquals(10, calculator.add("//#\n2#3#5")); // delimiter #
    }


    @Test
    void testNegativeNumbersThrowException() {
        StringCalculator calculator = new StringCalculator();

        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("-1,2");
        });
        assertEquals("negative numbers not allowed: -1", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("2,-3,-5");
        });
        assertEquals("negative numbers not allowed: -3,-5", exception2.getMessage());
    }

    @Test
    void testIgnoreNumbersGreaterThan1000() {
        StringCalculator calculator = new StringCalculator();

        assertEquals(2, calculator.add("2,1001"));      // 1001 ignored
        assertEquals(1002, calculator.add("2,1000"));   // 1000 included
        assertEquals(6, calculator.add("1,2,1001,3"));  // 1001 ignored
    }



}
