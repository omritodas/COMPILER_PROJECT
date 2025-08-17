// WordLengthMatcher.java
public class WordLengthMatcher {
    public static String match(String input) {
        String[] words = input.split("\\W+");
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (String word : words) {
            if (word.length() == 5) {
                sb.append(word).append("\n");
                count++;
            }
        }
        return "Words with length 5 (Total: " + count + "):\n" + sb.toString();
    }
}
