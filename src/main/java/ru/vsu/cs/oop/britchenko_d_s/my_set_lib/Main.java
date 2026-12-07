package ru.vsu.cs.oop.britchenko_d_s.my_set_lib;

public class Main {
    public static void main(String[] args) {
        System.out.println("Двусвязный список");
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addFirst(0);
        System.out.print("Исходный: ");
        list.print();

        list.add(2, 99);
        System.out.print("Вставили 99 на позицию 2: ");
        list.print();

        list.set(0, 10);
        System.out.print("Заменили элемент 0 на 10: ");
        list.print();

        System.out.println("Элемент на позиции 3: " + list.get(3));
        System.out.println("Индекс числа 99: " + list.indexOf(99));
        System.out.println("Есть ли 555: " + list.contains(555));

        list.move(0, 3);
        System.out.print("Переместили элемент 0 на позицию 3: ");
        list.print();

        list.swap(0, 1);
        System.out.print("Поменяли местами 0 и 1: ");
        list.print();

        list.reverse();
        System.out.print("Развернули: ");
        list.print();
        System.out.print("Обход с конца: ");
        list.printReverse();

        list.removeFirst();
        list.removeLast();
        System.out.print("Удалили первый и последний: ");
        list.print();

        list.removeAt(1);
        System.out.print("Удалили по индексу 1: ");
        list.print();

        list.removeValue(99);
        System.out.print("Удалили значение 99: ");
        list.print();

        list.clear();
        System.out.print("После очистки: ");
        list.print();
        System.out.println("Размер: " + list.size());

        System.out.println();
        System.out.println("Циклический список");
        CircularList c = new CircularList();
        c.addLast(1);
        c.addLast(2);
        c.addLast(3);
        c.addFirst(0);
        System.out.print("Исходный: ");
        c.print();

        c.add(2, 99);
        System.out.print("Вставили 99 на позицию 2: ");
        c.print();

        c.set(0, 10);
        System.out.print("Заменили элемент 0 на 10: ");
        c.print();

        System.out.println("Элемент на позиции 3: " + c.get(3));
        System.out.println("Индекс числа 99: " + c.indexOf(99));

        c.move(0, 3);
        System.out.print("Переместили элемент 0 на позицию 3: ");
        c.print();

        c.swap(0, 1);
        System.out.print("Поменяли местами 0 и 1: ");
        c.print();

        c.rotate(2);
        System.out.print("Сдвинули по кругу на 2: ");
        c.print();

        c.reverse();
        System.out.print("Развернули: ");
        c.print();

        c.removeFirst();
        c.removeLast();
        System.out.print("Удалили первый и последний: ");
        c.print();

        c.removeValue(99);
        System.out.print("Удалили значение 99: ");
        c.print();

        c.clear();
        System.out.print("После очистки: ");
        c.print();
    }
}
