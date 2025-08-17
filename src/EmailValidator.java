// EmailValidator.java
import java.util.regex.*;

public class EmailValidator {
    public static String validate(String input) {
        Pattern pattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}");
        Matcher matcher = pattern.matcher(input);

        StringBuilder result = new StringBuilder("Valid Emails Found:\n");
        boolean found = false;

        while (matcher.find()) {
            result.append(matcher.group()).append("\n");
            found = true;
        }

        return found ? result.toString() : "No valid email found.";
    }
}
