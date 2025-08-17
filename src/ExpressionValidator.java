// ExpressionValidator.java
public class ExpressionValidator {
    public static String validate(String input) {
        int operands = 0, operators = 0;
        boolean lastWasOperand = false;

        for (char ch : input.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                if (!lastWasOperand) {
                    operands++;
                    lastWasOperand = true;
                }
            } else if ("+-*/".indexOf(ch) >= 0) {
                operators++;
                lastWasOperand = false;
            }
        }

        return (operands > 1 && operators == operands - 1) ? "Valid Expression" : "Invalid Expression";
    }
}