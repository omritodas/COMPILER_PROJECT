// AlphanumericMatcher.java
public class AlphanumericMatcher {
    public static String match(String input) {
        String[] tokens = input.split("\\s+");
        StringBuilder sb = new StringBuilder("Alphanumeric Tokens:\n");
        for (String token : tokens) {
            if (token.matches("[a-zA-Z0-9]+")) {
                sb.append(token).append("\n");
            }
        }
        return sb.toString();
    }
}
