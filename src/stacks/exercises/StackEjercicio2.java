package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static String reverse(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    public void run() {
        System.out.println("Ejercicio 3.02 - Inversión de caracteres");
        String[] inputs = {"Java", "ab", "", "Hola Mundo", "aBc  D"};
        String[] expected = {"avaJ", "ba", "", "odnuM aloH", "D  cBa"};
        for (int i = 0; i < inputs.length; i++) {
            check(reverse(inputs[i]).equals(expected[i]));
            System.out.println("\"" + inputs[i] + "\" -> \"" + reverse(inputs[i]) + "\"");
        }
        System.out.println();
    }
}