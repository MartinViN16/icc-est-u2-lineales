package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static void push(Deque<Integer> stack, int value) {
        stack.push(value);
    }

    static int pop(Deque<Integer> stack) {
        if (stack.isEmpty()) throw new IllegalStateException("Pila vacía");
        return stack.pop();
    }

    static int peek(Deque<Integer> stack) {
        if (stack.isEmpty()) throw new IllegalStateException("Pila vacía");
        return stack.peek();
    }

    public void run() {
        System.out.println("Ejercicio 3.01 - Registro de números");

        Deque<Integer> stack = new ArrayDeque<>();
        push(stack, 4);
        push(stack, 7);
        int top = peek(stack);
        int removed = pop(stack);
        int size = stack.size();
        check(top == 7 && removed == 7 && size == 1);
        System.out.println("push 4, push 7, peek, pop, size -> " + top + ", " + removed + ", " + size);

        Deque<Integer> empty = new ArrayDeque<>();
        String popResult = "";
        String peekResult = "";
        try {
            pop(empty);
        } catch (IllegalStateException e) {
            popResult = "Pila vacía";
        }
        try {
            peek(empty);
        } catch (IllegalStateException e) {
            peekResult = "Pila vacía";
        }
        check(popResult.equals("Pila vacía") && peekResult.equals("Pila vacía"));
        System.out.println("pop, peek sobre pila vacía -> " + popResult + ", " + peekResult);

        Deque<Integer> extra = new ArrayDeque<>();
        push(extra, -3);
        push(extra, 10);
        int first = pop(extra);
        int second = pop(extra);
        check(first == 10 && second == -3 && extra.isEmpty());
        System.out.println("push -3, push 10, pop, pop -> " + first + ", " + second);
        System.out.println();
    }
}