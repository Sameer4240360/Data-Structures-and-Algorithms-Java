package infixtopostfix;

/**
 * Converts an infix expression to postfix using a stack.
 * Operands are single letters or digits. Supported operators: + - * / and brackets ( ).
 * The postfix output is separated by commas, for example A+B*C becomes A,B,C,*,+
 */
class Functions {
    InfixStack f;    // top of the stack

    void push(char n) {
        InfixStack y = new InfixStack();
        y.op = n;
        y.n = f;
        f = y;
    }

    char pop() {
        if (isEmpty()) return ' ';
        char n = f.op;
        f = f.n;
        return n;
    }

    boolean isEmpty() {
        if (f == null) {
            return true;
        } else {
            return false;
        }
    }

    char peek() {
        if (isEmpty()) return ' ';
        return f.op;
    }

    /**
     * Checks that the expression is well formed (valid characters, operands and operators
     * in the right places, balanced brackets).
     * @return an error message, or null if the expression is valid
     */
    String validate(String infix) {
        if (infix.isEmpty()) return "Expression is empty:";

        boolean expectOperand = true;   // true when an operand or '(' must come next
        int depth = 0;                  // number of open brackets

        for (int i = 0; i < infix.length(); i++) {
            char x = infix.charAt(i);
            if (Character.isLetterOrDigit(x)) {
                if (!expectOperand) return "Missing operator before '" + x + "':";
                expectOperand = false;
            } else if (x == '(') {
                if (!expectOperand) return "Missing operator before '(':";
                depth++;
            } else if (x == ')') {
                if (expectOperand) return "Missing operand before ')':";
                if (depth == 0) return "Unbalanced brackets: extra ')':";
                depth--;
            } else if (x == '+' || x == '-' || x == '*' || x == '/') {
                if (expectOperand) return "Missing operand before '" + x + "':";
                expectOperand = true;
            } else {
                return "Invalid character '" + x + "':";
            }
        }
        if (expectOperand) return "Expression ends with an operator:";
        if (depth != 0) return "Unbalanced brackets: missing ')':";
        return null;
    }

    String infixtpostFix(String infix) {
        f = null;
        int i = 0;
        String PF = "";
        while (i < infix.length()) {
            char x = infix.charAt(i);
            if (x == '*' || x == '/' || x == '-' || x == '+' || x == '(' || x == ')') {

                if (isEmpty() == true || peek() == '(' || x == '(') {
                    push(x);
                    i++;
                }
                else if (x == '*') {
                    if (peek() == '/' || peek() == '*') {
                        PF = PF + pop() + ",";
                    } else {
                        push(x);
                        i++;
                    }
                }
                else if (x == '/') {
                    if (peek() == '/' || peek() == '*') {
                        PF = PF + pop() + ",";
                    } else {
                        push(x);
                        i++;
                    }
                }
                else if (x == '+' || x == '-') {
                    if (peek() == '-' || peek() == '+' || peek() == '*' || peek() == '/') {
                        PF = PF + pop() + ",";
                    } else {
                        push(x);
                        i++;
                    }
                }
                else if (x == ')') {
                    while (peek() != '(') {
                        PF = PF + pop() + ",";
                    }
                    pop();
                    i++;
                }
            }
            else {

                PF = PF + x + ",";
                i++;
            }
        }

        while (isEmpty() != true) {
            PF = PF + pop() + ",";
        }

        if (PF.endsWith(",")) {
            PF = PF.substring(0, PF.length() - 1);
        }
        return PF;
    }
}
