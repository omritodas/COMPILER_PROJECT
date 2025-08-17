// TokenClassifier.java
public class TokenClassifier {
    public static String classify(String input) {
        StringBuilder output = new StringBuilder();
        StringBuilder token = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                token.append(ch);
            } else {
                if (token.length() > 0) {
                    output.append("Token: ").append(token).append(", ");
                    token.setLength(0);
                }
            }
        }

        if (token.length() > 0) {
            output.append("Token: ").append(token);
        } else if (output.length() >= 2) {
            output.setLength(output.length() - 2); // remove trailing comma and space
        }

        return output.toString();
    }
}
