package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {
    @Test
    void validInput() {
        assertEquals(7, Main.calculate("3", "4", "+"));
    }

    @Test
    void stringInsteadOfNumber() {
        assertThrows(NumberFormatException.class, () -> Main.calculate("abc", "4", "+"));
        assertThrows(NumberFormatException.class, () -> Main.calculate("3", "x", "*"));
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> Main.calculate("3", "0", "/"));
    }

    @Test
    void unknownOperation() {
        assertThrows(InvalidInputException.class, () -> Main.calculate("3", "4", "%"));
    }

    @Test
    void sqrtOfNegative() {
        assertThrows(InvalidInputException.class, () -> Main.calculate("-9", "0", "sqrt"));
    }
}
