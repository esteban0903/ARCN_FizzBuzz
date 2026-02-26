import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;

import org.junit.jupiter.api.Test;

class FizzBuzz_isMultipleOf_Test {

    @Test
    void Should_ReturnTrue_When_NumberIsMultipleOfDivisor() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        // Arrange
        int number = 15;
        int divisor = 3;
        boolean expected = true;
        // Act
        boolean result = FizzBuzz.isMultipleOf(number, divisor);
        // Assert
        assertTrue(result == expected);
    }

    @Test
    void Should_ReturnFalse_When_NumberIsNotMultipleOfDivisor() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        // Arrange
        int number = 14;
        int divisor = 3;
        boolean expected = false;
        // Act
        boolean result = FizzBuzz.isMultipleOf(number, divisor);
        // Assert
        assertTrue(result == expected);
    }


}
