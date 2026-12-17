package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static class MinStack {
        private final Deque<Integer> data = new ArrayDeque<>();
        private final Deque<Integer> mins = new ArrayDeque<>();

        void push(int value) {
            data.push(value);
            if (mins.isEmpty() || value <= mins.peek()) mins.push(value);
        }

        int pop() {
            if (data.isEmpty()) throw new IllegalStateException("Pila vacía");
            int value = data.pop();
            if (value == mins.peek()) mins.pop();
            return value;
        }

        int peek() {
            if (data.isEmpty()) throw new IllegalStateException("Pila vacía");
            return data.peek();
        }

        int min() {
            if (mins.isEmpty()) throw new IllegalStateException("Pila vacía");
            return mins.peek();
        }
    }

    public void run() {
        System.out.println("Ejercicio 3.09 - Pila con consulta del mínimo");

        MinStack a = new MinStack();
        a.push(5);
        a.push(2);
        a.push(2);
        int popA = a.pop();
        int minA = a.min();
        check(popA == 2 && minA == 2);
        System.out.println("push 5, push 2, push 2, pop, min -> pop = " + popA + "; min = " + minA);

        MinStack b = new MinStack();
        b.push(4);
        b.push(1);
        int popB = b.pop();
        int minB = b.min();
        check(popB == 1 && minB == 4);
        System.out.println("push 4, push 1, pop, min -> pop = " + popB + "; min = " + minB);

        MinStack c = new MinStack();
        c.push(3);
        c.push(1);
        c.push(1);
        c.pop();
        c.pop();
        check(c.min() == 3);
        System.out.println("push 3, push 1, push 1, pop, pop, min -> " + c.min());

        MinStack d = new MinStack();
        boolean rejected = false;
        try {
            d.min();
        } catch (IllegalStateException e) {
            rejected = true;
        }
        check(rejected);
        System.out.println("min sobre pila vacía -> Pila vacía");
        System.out.println();
    }
}