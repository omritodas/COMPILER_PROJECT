// KeywordChecker.java
public class KeywordChecker {
    private static final String[] keywords = {
            "int", "float", "if", "else", "while", "for", "char", "return", "void", "double"
    };

    public static String check(String input) {
        for (String kw : keywords) {
            if (input.trim().equals(kw)) return "It is a C keyword.";
        }
        return "Not a C keyword.";
    }
}
