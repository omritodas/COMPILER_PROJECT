// ArticleIdentifier.java
public class ArticleIdentifier {
    public static String identify(String input) {
        int aCount = 0, anCount = 0, theCount = 0;
        input = input.toLowerCase();

        String[] tokens = input.split("[\\s.,!?]+");

        for (String word : tokens) {
            switch (word) {
                case "a": aCount++; break;
                case "an": anCount++; break;
                case "the": theCount++; break;
            }
        }

        return "Analysis of the given input:\n" +
                "A - " + aCount + "\n" +
                "An - " + anCount + "\n" +
                "The - " + theCount;
    }
}
