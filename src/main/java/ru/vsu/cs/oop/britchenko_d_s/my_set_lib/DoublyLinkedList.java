package ru.vsu.cs.oop.britchenko_d_s.my_set_lib;

public class DoublyLinkedList {
    private Node head;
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
        if (head == null) {
            head = n;
            tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
        size++;
    }

    public void addLast(int value) {
        Node n = new Node(value);
        if (tail == null) {
            head = n;
            tail = n;
        } else {
            n.prev = tail;
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public void print() {
        Node cur = head;
        System.out.print("[");
        while (cur != null) {
            System.out.print(cur.value);
            if (cur.next != null) {
                System.out.print(" <-> ");
            }
            cur = cur.next;
        }
        System.out.println("]");
    }

    public void printReverse() {
        Node cur = tail;
        System.out.print("[");
        while (cur != null) {
            System.out.print(cur.value);
            if (cur.prev != null) {
                System.out.print(" <-> ");
            }
            cur = cur.prev;
        }
        System.out.println("]");
    }
}