// WhitespaceCounter.java
public class WhitespaceCounter {
    public static String count(String input) {
        long count = input.chars().filter(Character::isWhitespace).count();
        return "Total white spaces: " + count;
    }
}
