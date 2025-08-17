// Handler.java
public class Handler {
    public static String handleOption(int option, String input) {
        switch (option) {
            case 0: return "Length: " + input.length(); // String length
            case 1: return KeywordChecker.check(input); // C Keyword Check
            case 2: return IdentifierCounter.count(input); // Identifier Count
            case 3: return CharCounter.count(input); // Vowels, consonants, digits, punctuation
            case 4: return TokenClassifier.classify(input); // Token classification
            case 5: return CommentIdentifier.identify(input); // Comment identifier
            case 6: return CFGValidator.validate(input); // CFG validation
            case 7: return ArticleIdentifier.identify(input); // Article identifier
            case 8: return WordLengthMatcher.match(input); // Match by length
            case 9: return AlphanumericMatcher.match(input); // Alphanumeric matcher
            case 10: return WhitespaceCounter.count(input); // Count whitespaces
            case 11: return WhitespaceRemover.remove(input); // Remove whitespaces
            case 12: return CharacterClassifier.classify(input); // Separate vowels, consonants, etc.
            case 13: return ExpressionValidator.validate(input); // Operands & operators check
            case 14: return LineCounter.count(input); // Line counter
            case 15: return CommentRemover.remove(input); // Remove comments
            case 16: return ParenthesesBalancer.check(input); // Parentheses balance check
            case 17: return DigitCounter.count(input); // Count digits
            case 18: return EmailValidator.validate(input); // Email validation
            default: return "Invalid Option";
        }
    }
}
