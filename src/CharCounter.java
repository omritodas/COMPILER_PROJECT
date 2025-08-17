// CharCounter.java
public class CharCounter {
    public static String count(String input) {
        int vowels = 0, consonants = 0, digits = 0, spaces = 0, punctuations = 0;
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) digits++;
            else if (Character.isWhitespace(c)) spaces++;
            else if ("aeiouAEIOU".indexOf(c) != -1) vowels++;
            else if (Character.isLetter(c)) consonants++;
            else punctuations++;
        }
        return String.format("Vowels: %d, Consonants: %d, Digits: %d, Spaces: %d, Punctuations: %d",
                vowels, consonants, digits, spaces, punctuations);
    }
}