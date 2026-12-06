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

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
    }

    private Node getNode(int index) {
        checkIndex(index);
        Node cur;
        if (index < size / 2) {
            cur = head;
            for (int i = 0; i < index; i++) {
                cur = cur.next;
            }
        } else {
            cur = tail;
            for (int i = size - 1; i > index; i--) {
                cur = cur.prev;
            }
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
            Node next = getNode(index);
            Node prev = next.prev;
            Node n = new Node(value);
            n.prev = prev;
            n.next = next;
            prev.next = n;
            next.prev = n;
            size++;
        }
    }

    public int indexOf(int value) {
        Node cur = head;
        int i = 0;
        while (cur != null) {
            if (cur.value == value) {
                return i;
            }
            cur = cur.next;
            i++;
        }
        return -1;
    }

    public boolean contains(int value) {
        return indexOf(value) != -1;
    }

    public int removeFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        int v = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return v;
    }

    public int removeLast() {
        if (tail == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        int v = tail.value;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        return v;
    }

    public int removeAt(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        Node n = getNode(index);
        n.prev.next = n.next;
        n.next.prev = n.prev;
        size--;
        return n.value;
    }

    public boolean removeValue(int value) {
        int i = indexOf(value);
        if (i == -1) {
            return false;
        }
        removeAt(i);
        return true;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // переносит элемент с позиции from на позицию to
    public void move(int from, int to) {
        checkIndex(from);
        checkIndex(to);
        int v = removeAt(from);
        add(to, v);
    }

    public void swap(int i, int j) {
        int a = get(i);
        int b = get(j);
        set(i, b);
        set(j, a);
    }

    public void reverse() {
        Node cur = head;
        while (cur != null) {
            Node tmp = cur.next;
            cur.next = cur.prev;
            cur.prev = tmp;
            cur = tmp;
        }
        Node tmp = head;
        head = tail;
        tail = tmp;
    }
}