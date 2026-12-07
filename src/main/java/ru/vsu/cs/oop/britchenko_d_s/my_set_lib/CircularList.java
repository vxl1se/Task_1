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

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
    }

    private Node getNode(int index) {
        checkIndex(index);
        Node cur = tail.next;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur;
    }

    public int get(int index) {
        return getNode(index).value;
    }

    public void set(int index, int value) {
        getNode(index).value = value;
    }

    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        if (index == 0) {
            addFirst(value);
        } else if (index == size) {
            addLast(value);
        } else {
            Node prev = getNode(index - 1);
            Node n = new Node(value);
            n.next = prev.next;
            prev.next = n;
            size++;
        }
    }

    public int indexOf(int value) {
        if (tail == null) {
            return -1;
        }
        Node cur = tail.next;
        for (int i = 0; i < size; i++) {
            if (cur.value == value) {
                return i;
            }
            cur = cur.next;
        }
        return -1;
    }

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }
}
