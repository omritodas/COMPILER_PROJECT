// ParenthesesBalancer.java
public class ParenthesesBalancer {
    public static String check(String input) {
        int balance = 0;
        for (char ch : input.toCharArray()) {
            if (ch == '(') balance++;
            else if (ch == ')') balance--;
            if (balance < 0) return "Unbalanced Parantheses";
        }
        return balance == 0 ? "Balanced Parantheses" : "Unbalanced Parantheses";
    }
}