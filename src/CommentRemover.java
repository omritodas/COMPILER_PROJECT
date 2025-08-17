// CommentRemover.java
public class CommentRemover {
    public static String remove(String input) {
        return input.replaceAll("//.*", "")
                .replaceAll("/\\*.*?\\*/", "")
                .replaceAll("(?m)^\\s*\\n", "");
    }
}