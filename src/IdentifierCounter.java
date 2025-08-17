// IdentifierCounter.java
public class IdentifierCounter {
    public static String count(String input) {
        int count = 0;
        String word = "";

        for (char ch : input.toCharArray()) {
            if (Character.isLetterOrDigit(ch) || ch == '_') {
                word += ch;
            } else {
                if (!word.isEmpty()) {
                    if (isIdentifier(word)) count++;
                    word = "";
                }
            }
        }

        if (!word.isEmpty() && isIdentifier(word)) {
            count++;
        }

        return "Identifier Count: " + count;
    }

    private static boolean isIdentifier(String word) {
        if (word.isEmpty() || !Character.isLetter(word.charAt(0))) return false;

        for (char ch : word.toCharArray()) {
            if (!Character.isLetterOrDigit(ch) && ch != '_') return false;
        }

        return true;
    }
}
