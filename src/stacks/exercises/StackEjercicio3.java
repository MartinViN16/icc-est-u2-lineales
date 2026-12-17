package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio3 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static String toBinary(int n) {
        if (n < 0) throw new IllegalArgumentException("Entero negativo");
        if (n == 0) return "0";

        Deque<Integer> stack = new ArrayDeque<>();
        while (n > 0) {
            stack.push(n % 2);
            n /= 2;
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    public void run() {
        System.out.println("Ejercicio 3.05 - Conversión decimal a binario");
        int[] inputs = {13, 8, 0, 1, 255};
        String[] expected = {"1101", "1000", "0", "1", "11111111"};
        for (int i = 0; i < inputs.length; i++) {
            check(toBinary(inputs[i]).equals(expected[i]));
            System.out.println(inputs[i] + " -> " + toBinary(inputs[i]));
        }

        boolean rejected = false;
        try {
            toBinary(-4);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(rejected);
        System.out.println("-4 -> Entero negativo");
        System.out.println();
    }
}