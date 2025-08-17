// CFGValidator.java
public class CFGValidator {
    public static String validate(String expr) {
        boolean valid = true;

        expr = expr.trim();
        int len = expr.length();

        for (int i = 0; i < len - 1; i++) {
            if ((expr.charAt(i) == '+' || expr.charAt(i) == '*') &&
                    (expr.charAt(i + 1) == '+' || expr.charAt(i + 1) == '*')) {
                valid = false;
                break;
            }
        }

        // Check if expression starts or ends with an operator
        if (len > 0 && (expr.charAt(0) == '+' || expr.charAt(0) == '*' ||
                expr.charAt(len - 1) == '+' || expr.charAt(len - 1) == '*')) {
            valid = false;
        }

        return valid ? "Valid Expression" : "Invalid Expression";
    }
}
