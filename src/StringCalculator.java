import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;


public class StringCalculator {
    public int add(String numbers) {
        if (numbers.isEmpty()) return 0;

        String delimiter = ",";
        if (numbers.startsWith("//")) {
            int delimiterEnd = numbers.indexOf("\n");
            delimiter = numbers.substring(2, delimiterEnd);
            numbers = numbers.substring(delimiterEnd + 1);
        }

        numbers = numbers.replace("\n", delimiter);
        String[] nums = numbers.split(java.util.regex.Pattern.quote(delimiter));
        int sum = 0;
        for (String n : nums) {
            sum += Integer.parseInt(n);
        }
        return sum;
    }


}
