package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio7 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static int[] dailyTemperatures(int[] temps) {
        int[] answer = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temps.length; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int previous = stack.pop();
                answer[previous] = i - previous;
            }
            stack.push(i);
        }
        return answer;
    }

    public void run() {
        System.out.println("Ejercicio 3.12 - Temperaturas futuras");
        int[][] inputs = {{30, 25, 28, 35}, {20, 20, 21}, {30, 20, 10}, {}, {10, 20, 30, 40}};
        int[][] expected = {{3, 1, 1, 0}, {2, 1, 0}, {0, 0, 0}, {}, {1, 1, 1, 0}};
        for (int i = 0; i < inputs.length; i++) {
            check(Arrays.equals(dailyTemperatures(inputs[i]), expected[i]));
            System.out.println(Arrays.toString(inputs[i]) + " -> " + Arrays.toString(dailyTemperatures(inputs[i])));
        }
        System.out.println();
    }
}