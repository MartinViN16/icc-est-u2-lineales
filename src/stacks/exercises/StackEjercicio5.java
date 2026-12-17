package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class StackEjercicio5 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static int removeAll(Deque<Integer> stack, int target) {
        Deque<Integer> aux = new ArrayDeque<>();
        int removed = 0;
        while (!stack.isEmpty()) {
            int value = stack.pop();
            if (value == target) removed++;
            else aux.push(value);
        }
        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }
        return removed;
    }

    static Deque<Integer> build(int[] values) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int value : values) {
            stack.push(value);
        }
        return stack;
    }

    static String show(Deque<Integer> stack) {
        List<Integer> items = new ArrayList<>(stack);
        Collections.reverse(items);
        return items.toString();
    }

    public void run() {
        System.out.println("Ejercicio 3.07 - Eliminación de un valor");
        int[][] stacks = {{2, 4, 2, 7}, {1, 3}, {5, 5}, {}, {1, 2, 1, 3, 1}};
        int[] targets = {2, 8, 5, 1, 1};
        String[] expectedStates = {"[4, 7]", "[1, 3]", "[]", "[]", "[2, 3]"};
        int[] expectedCounts = {2, 0, 2, 0, 3};
        for (int i = 0; i < stacks.length; i++) {
            Deque<Integer> stack = build(stacks[i]);
            String before = show(stack);
            int count = removeAll(stack, targets[i]);
            check(show(stack).equals(expectedStates[i]) && count == expectedCounts[i]);
            System.out.println(before + "; " + targets[i] + " -> " + show(stack) + "; " + count);
        }
        System.out.println();
    }
}