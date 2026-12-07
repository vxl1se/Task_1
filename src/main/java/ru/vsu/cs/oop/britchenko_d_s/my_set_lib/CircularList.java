package ru.vsu.cs.oop.britchenko_d_s.my_set_lib;

public class CircularList {
    private Node tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int value) {
        Node n = new Node(value);
        if (tail == null) {
            tail = n;
            n.next = n;
        } else {
            n.next = tail.next;
            tail.next = n;
        }
        size++;
    }

    public void addLast(int value) {
        addFirst(value);
        tail = tail.next;
    }

    public void print() {
        if (tail == null) {
            System.out.println("[]");
            return;
        }
        Node cur = tail.next;
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(cur.value);
            if (i < size - 1) {
                System.out.print(" -> ");
            }
            cur = cur.next;
        }
        System.out.println("] (дальше снова " + tail.next.value + ")");
    }
}
