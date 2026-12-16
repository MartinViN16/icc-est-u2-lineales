package stacks.exercises;

public class StackEjercicio4 {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static class PilaFija {
        private final int[] data;
        private int size;

        PilaFija(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("Capacidad inválida");
            data = new int[capacity];
        }

        void push(int value) {
            if (size == data.length) throw new IllegalStateException("Pila llena");
            data[size++] = value;
        }

        int pop() {
            if (isEmpty()) throw new IllegalStateException("Pila vacía");
            return data[--size];
        }

        int peek() {
            if (isEmpty()) throw new IllegalStateException("Pila vacía");
            return data[size - 1];
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }

        public String toString() {
            StringBuilder result = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                if (i > 0) result.append(", ");
                result.append(data[i]);
            }
            return result.append("]").toString();
        }
    }

    public void run() {
        System.out.println("Ejercicio 3.04 - Pila de capacidad fija");

        PilaFija a = new PilaFija(2);
        a.push(4);
        a.push(5);
        boolean rejected = false;
        try {
            a.push(6);
        } catch (IllegalStateException e) {
            rejected = true;
        }
        check(rejected && a.toString().equals("[4, 5]"));
        System.out.println("capacidad 2; push 4, push 5, push 6 -> Rechazar 6; " + a);

        PilaFija b = new PilaFija(1);
        b.push(8);
        int returned = b.pop();
        b.push(9);
        check(returned == 8 && b.toString().equals("[9]"));
        System.out.println("capacidad 1; push 8, pop, push 9 -> Retorno " + returned + "; " + b);

        PilaFija c = new PilaFija(3);
        boolean emptyRejected = false;
        try {
            c.pop();
        } catch (IllegalStateException e) {
            emptyRejected = true;
        }
        check(emptyRejected && c.isEmpty());
        System.out.println("capacidad 3; pop sobre pila vacía -> Rechazar pop; " + c);

        boolean invalid = false;
        try {
            new PilaFija(0);
        } catch (IllegalArgumentException e) {
            invalid = true;
        }
        check(invalid);
        System.out.println("capacidad 0 -> Rechazar capacidad");
        System.out.println();
    }
}