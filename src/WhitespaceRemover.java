// WhitespaceRemover.java
public class WhitespaceRemover {
    public static String remove(String input) {
        return input.replaceAll("\\s+", "");
    }
}
