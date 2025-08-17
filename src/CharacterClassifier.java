// CharacterClassifier.java
public class CharacterClassifier {
    public static String classify(String input) {
        StringBuilder vowels = new StringBuilder("Vowels: ");
        StringBuilder consonants = new StringBuilder("Consonants: ");
        StringBuilder digits = new StringBuilder("Digits: ");
        StringBuilder punctuations = new StringBuilder("Punctuations: ");

        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                if ("aeiouAEIOU".indexOf(ch) >= 0) vowels.append(ch).append(" ");
                else consonants.append(ch).append(" ");
            } else if (Character.isDigit(ch)) digits.append(ch).append(" ");
            else if (!Character.isWhitespace(ch)) punctuations.append(ch).append(" ");
        }

        return vowels + "\n" + consonants + "\n" + digits + "\n" + punctuations;
    }
}
