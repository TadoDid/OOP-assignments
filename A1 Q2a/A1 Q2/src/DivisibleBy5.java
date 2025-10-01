import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DivisibleBy5 {
    public static void main(String[] args) {
        // Create an ArrayList with the given numbers
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 4, 5, 20, 30, 6));

        // Use a stream to filter numbers divisible by 5
        List<Integer> divisibleBy5 = numbers.stream()
                .filter(n -> n % 5 == 0)
                .collect(Collectors.toList());

        // Print the filtered numbers
        System.out.println("Numbers divisible by 5: " + divisibleBy5);
    }
}
