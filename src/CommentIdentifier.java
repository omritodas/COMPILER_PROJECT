// CommentIdentifier.java
import java.util.Scanner;

public class CommentIdentifier {
    public static String identify(String input) {
        StringBuilder result = new StringBuilder();
        Scanner scanner = new Scanner(input);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) continue;

            if (line.contains("//")) {
                result.append("Single-line comment detected: ")
                        .append(line.substring(line.indexOf("//"))).append("\n\n");
            } else if (line.contains("/*") && line.contains("*/")) {
                result.append("Multi-line comment detected: ")
                        .append(line).append("\n\n");
            } else {
                result.append("(No comments in line)\n");
            }
        }

        scanner.close();
        return result.toString();
    }
}
