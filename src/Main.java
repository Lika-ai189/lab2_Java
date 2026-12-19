import java.util.Scanner;
import java.util.Arrays;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Лабораторная работа №2, Вариант 1 ===");
            System.out.println("1. Задание 1.1: Точка координат");
            System.out.println("2. Задание 2.1: Линия");
            System.out.println("3. Задание 3.1: Студент");
            System.out.println("4. Задание 4.1: Создаем Точку");
            System.out.println("5. Задание 4.2: Создаем Линию");
            System.out.println("6. Задание 5.3: Длина Линии");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");
            int choice = readInt();
            switch (choice) {
                case 1: task1_1(); break;
                case 2: task2_1(); break;
                case 3: task3_1(); break;
                case 4: task4_1(); break;
                case 5: task4_2(); break;
                case 6: task5_3(); break;
                case 0: System.out.println("Выход."); return;
                default: System.out.println("Неверный пункт.");
            }
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    // Задание 1.1
    private static void task1_1() {
        System.out.println("\n--- Задание 1.1: Точка координат ---");
        System.out.println("Создадим три точки с разными координатами.");
        Point[] points = new Point[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Точка " + (i + 1) + ":");
            System.out.print("  X: ");
            int x = readInt();
            System.out.print("  Y: ");
            int y = readInt();
            points[i] = new Point(x, y);
        }
        System.out.println("Созданные точки:");
        for (Point p : points) {
            System.out.println(p);
        }
    }

    // Задание 2.1
    private static void task2_1() {
        System.out.println("\n--- Задание 2.1: Линия ---");
        // Линия 1
        System.out.println("Создание Линии 1:");
        System.out.print("  X1: "); int x1 = readInt();
        System.out.print("  Y1: "); int y1 = readInt();
        System.out.print("  X2: "); int x2 = readInt();
        System.out.print("  Y2: "); int y2 = readInt();
        Line line1 = new Line(x1, y1, x2, y2);

        // Линия 2 (горизонтальная на высоте 10 от 5 до 25)
        Line line2 = new Line(5, 10, 25, 10);
        System.out.println("Линия 2 создана: " + line2);

        // Линия 3
        Line line3 = new Line(line1.getStart(), line2.getEnd());
        System.out.println("Линия 3 создана: " + line3);

        System.out.println("\nИсходное состояние:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);

        System.out.println("\nИзменяем координаты Линии 1 и Линии 2...");
        System.out.println("Новые координаты Линии 1:");
        System.out.print("  X1: "); x1 = readInt();
        System.out.print("  Y1: "); y1 = readInt();
        System.out.print("  X2: "); x2 = readInt();
        System.out.print("  Y2: "); y2 = readInt();
        line1.setStart(new Point(x1, y1));
        line1.setEnd(new Point(x2, y2));

        System.out.println("Новые координаты Линии 2 (горизонтальная на высоте 10):");
        System.out.print("  X1: "); x1 = readInt();
        System.out.print("  X2: "); x2 = readInt();
        line2.setStart(new Point(x1, 10));
        line2.setEnd(new Point(x2, 10));

        // Обновляем Линию 3, чтобы сохранить связь
        line3.setStart(line1.getStart());
        line3.setEnd(line2.getEnd());

        System.out.println("\nПосле изменения Линии 1 и 2 (Линия 3 обновлена):");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);

        System.out.println("\nИзменяем координаты Линии 1, не меняя Линию 3...");
        System.out.print("Новые X1: "); x1 = readInt();
        System.out.print("Новые Y1: "); y1 = readInt();
        System.out.print("Новые X2: "); x2 = readInt();
        System.out.print("Новые Y2: "); y2 = readInt();
        line1.setStart(new Point(x1, y1));
        line1.setEnd(new Point(x2, y2));

        System.out.println("\nИтоговое состояние:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3 + " (осталась без изменений)");
    }

    // Задание 3.1
    private static void task3_1() {
        System.out.println("\n--- Задание 3.1: Студент ---");
        // Создание Васи
        System.out.println("Создание студента Васи:");
        System.out.print("  Имя: ");
        String vasyaName = scanner.nextLine().trim();
        System.out.print("  Количество оценок: ");
        int n = readInt();
        int[] vasyaGrades = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("  Оценка " + (i + 1) + ": ");
            vasyaGrades[i] = readInt();
        }
        Student vasya = new Student(vasyaName, vasyaGrades);

        // Петя с тем же массивом (поверхностное копирование)
        System.out.print("Имя студента Пети: ");
        String petyaName = scanner.nextLine().trim();
        Student petya = new Student(petyaName, vasya.getGrades());

        System.out.println("\nДо изменения:");
        System.out.println("Вася: " + vasya);
        System.out.println("Петя: " + petya);

        // Меняем первую оценку Пети
        if (petya.getGrades().length > 0) {
            petya.getGrades()[0] = 5;
        } else {
            System.out.println("У Пети нет оценок для изменения.");
        }

        System.out.println("\nПосле изменения первой оценки Пети на 5:");
        System.out.println("Вася: " + vasya);
        System.out.println("Петя: " + petya);
        System.out.println("Объяснение: Вася и Петя используют один и тот же массив оценок, " +
                "поэтому изменение оценки у Пети привело к изменению оценки у Васи.");

        // Андрей с глубоким копированием
        System.out.print("Имя студента Андрея: ");
        String andreyName = scanner.nextLine().trim();
        int[] andreyGrades = Arrays.copyOf(vasya.getGrades(), vasya.getGrades().length);
        Student andrey = new Student(andreyName, andreyGrades);

        // Меняем первую оценку Васи
        if (vasya.getGrades().length > 0) {
            vasya.getGrades()[0] = 4;
        }

        System.out.println("\nПосле изменения первой оценки Васи на 4 (Андрей имеет копию массива):");
        System.out.println("Вася: " + vasya);
        System.out.println("Петя: " + petya);
        System.out.println("Андрей: " + andrey);
    }

    // Задание 4.1
    private static void task4_1() {
        System.out.println("\n--- Задание 4.1: Создаем Точку ---");
        Point p1 = new Point(3, 5);
        Point p2 = new Point(25, 6);
        Point p3 = new Point(7, 8);
        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("Точка 3: " + p3);
    }

    // Задание 4.2
    private static void task4_2() {
        System.out.println("\n--- Задание 4.2: Создаем Линию ---");
        // Линия 1 через точки
        System.out.println("Создание Линии 1 с использованием точек:");
        System.out.print("  X1: "); int x1 = readInt();
        System.out.print("  Y1: "); int y1 = readInt();
        System.out.print("  X2: "); int x2 = readInt();
        System.out.print("  Y2: "); int y2 = readInt();
        Point start1 = new Point(x1, y1);
        Point end1 = new Point(x2, y2);
        Line line1 = new Line(start1, end1);
        System.out.println("Линия 1: " + line1);

        // Линия 2 через четыре числа
        System.out.println("Создание Линии 2 с использованием четырех чисел:");
        System.out.print("  X1: "); x1 = readInt();
        System.out.print("  Y1: "); y1 = readInt();
        System.out.print("  X2: "); x2 = readInt();
        System.out.print("  Y2: "); y2 = readInt();
        Line line2 = new Line(x1, y1, x2, y2);
        System.out.println("Линия 2: " + line2);

        // Линия 3
        Line line3 = new Line(line1.getStart(), line2.getEnd());
        System.out.println("Линия 3 (начало как у Линии 1, конец как у Линии 2): " + line3);
        System.out.println("\nВсе линии созданы.");
    }

    // Задание 5.3
    private static void task5_3() {
        System.out.println("\n--- Задание 5.3: Длина Линии ---");
        Line line = new Line(1, 1, 10, 15);
        System.out.println("Линия: " + line);
        System.out.println("Длина линии: " + line.distance());

        System.out.println("\nХотите вычислить длину своей линии? (1 - да, 0 - нет)");
        int choice = readInt();
        if (choice == 1) {
            System.out.print("  X1: "); int x1 = readInt();
            System.out.print("  Y1: "); int y1 = readInt();
            System.out.print("  X2: "); int x2 = readInt();
            System.out.print("  Y2: "); int y2 = readInt();
            Line userLine = new Line(x1, y1, x2, y2);
            System.out.println("Ваша линия: " + userLine);
            System.out.println("Длина: " + userLine.distance());
        }
    }
}
