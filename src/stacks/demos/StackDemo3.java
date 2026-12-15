package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    static int evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int right = stack.pop();
            int left = stack.pop();
            int result;

            switch (token) {
                case "+": result = left + right; break;
                case "-": result = left - right; break;
                case "*": result = left * right; break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = left / right;
            }
            stack.push(result);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return stack.pop();
    }

    public void run() {
        System.out.println("Demo 3 - Evaluación de expresiones posfijas");
        String[] inputs = {"8 3 - 2 *", "7 2 /", "-4 2 *", "5", "2 +", "2 3", "4 0 /", "x"};
        for (String input : inputs) {
            try {
                System.out.println("\"" + input + "\" -> " + evaluate(input));
            } catch (IllegalArgumentException e) { // incluye NumberFormatException
                System.out.println("\"" + input + "\" -> Error (" + e.getClass().getSimpleName()
                        + "): " + e.getMessage());
            }
        }
        System.out.println();
    }
}