// DigitCounter.java
public class DigitCounter {
    public static String count(String input) {
        long count = input.chars().filter(Character::isDigit).count();
        return "Digit Count: " + count;
    }
}