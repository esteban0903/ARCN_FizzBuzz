import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzMethodTest {

    @Test
    void Should_ReturnNumber_When_NotMultipleOf3Or5() {
        // Arrange
        int input = 1;
        String expected = "1";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnFizzBuzz_When_Zero() {
        // Arrange
        int input = 0;
        String expected = "fizzbuzz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnFizz_When_NegativeMultipleOf3() {
        // Arrange
        int input = -3;
        String expected = "fizz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnBuzz_When_NegativeMultipleOf5() {
        // Arrange
        int input = -5;
        String expected = "buzz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnFizzBuzz_When_NegativeMultipleOf15() {
        // Arrange
        int input = -15;
        String expected = "fizzbuzz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnNumber_When_NegativeNonMultiple() {
        // Arrange
        int input = -2;
        String expected = "-2";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnFizz_When_MultipleOf3() {
        // Arrange
        int input = 3;
        String expected = "fizz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnBuzz_When_MultipleOf5() {
        // Arrange
        int input = 5;
        String expected = "buzz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    void Should_ReturnFizzBuzz_When_MultipleOf3And5() {
        // Arrange
        int input = 15;
        String expected = "fizzbuzz";
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals(expected, result);
    }
}
