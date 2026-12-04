# 14 - Infix to Postfix Converter

Converts an infix expression to postfix with a **stack** (linked list). Operands are single letters or digits and the
operators are `+ - * /` with brackets. The result is separated by commas.

| Infix | Postfix |
|---|---|
| `A+B*C` | `A,B,C,*,+` |
| `(A+B)*C` | `A,B,+,C,*` |
| `A/B*C+D` | `A,B,/,C,*,D,+` |

The expression is checked first, so wrong input (unbalanced brackets, missing operand, invalid character)
shows a clear error message. Type `exit` to quit.

## Run
```bash
javac -d out 14-infix-to-postfix/src/infixtopostfix/*.java
java -cp out infixtopostfix.Main
```
