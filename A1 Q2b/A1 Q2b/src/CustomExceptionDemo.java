
// Main class
public class CustomExceptionDemo {
    // Method that throws the custom exception
    public static void checkNumber(int number) throws MyCustomException {
        if (number < 0) {
            throw new MyCustomException("Error: Negative numbers are not allowed!");
        } else {
            System.out.println("You entered: " + number);
        }
    }

    public static void main(String[] args) {
        int[] numbers = {10, -5, 20};

        for (int num : numbers) {
            try {
                checkNumber(num);
            } catch (MyCustomException e) {
                System.out.println(e.getMessage()); // Display the custom exception message
            }
        }
    }
}
