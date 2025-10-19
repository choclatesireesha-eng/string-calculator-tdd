import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;


public class StringCalculator {
    public int add(String numbers) {
        if (numbers.isEmpty()) return 0;

        numbers = numbers.replace("\n", ","); // replace newlines with comma
        String[] nums = numbers.split(",");
        int sum = 0;
        for (String n : nums) {
            sum += Integer.parseInt(n);
        }
        return sum;
    }

}
