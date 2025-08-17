// LineCounter.java
public class LineCounter {
    public static String count(String input) {
        String[] lines = input.split("\\r?\\n");
        return "Total Lines: " + lines.length;
    }
}