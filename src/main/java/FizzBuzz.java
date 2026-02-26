public class FizzBuzz {
    private static final String FIZZ = "fizz";
    private static final String BUZZ = "buzz";
    private static final String FIZZ_BUZZ = "fizzbuzz";

    public static String fizzbuzz(int n) {
        boolean isMultipleOfThree = isMultipleOf(n, 3);
        boolean isMultipleOfFive = isMultipleOf(n, 5);

        if (isMultipleOfThree && isMultipleOfFive) {
            return FIZZ_BUZZ;

        } else if (isMultipleOfThree){
            return FIZZ;

        } else if (isMultipleOfFive){
            return BUZZ;
        }
        
        return String.valueOf(n);
    }

    static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}