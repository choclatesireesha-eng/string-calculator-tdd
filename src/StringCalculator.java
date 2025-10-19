import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String numbers) {
        if (numbers.isEmpty()) return 0;

        String delimiter = ","; // default delimiter

        // Check for custom delimiter
        if (numbers.startsWith("//")) {
            int delimiterEnd = numbers.indexOf("\n");
            delimiter = numbers.substring(2, delimiterEnd);
            numbers = numbers.substring(delimiterEnd + 1);
        }

        // Replace newlines with the current delimiter
        numbers = numbers.replace("\n", delimiter);

        // Split using delimiter (escape special characters)
        String[] nums = numbers.split(Pattern.quote(delimiter));
        int sum = 0;
        List<Integer> negatives = new ArrayList<>();

        for (String n : nums) {
            int num = Integer.parseInt(n);
            if (num < 0) {
                negatives.add(num);
            } else if (num <= 1000) {  // ignore numbers > 1000
                sum += num;
            }
        }


        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("negative numbers not allowed: " + negatives.toString().replaceAll("[\\[\\] ]", ""));
        }

        return sum;
    }
}
