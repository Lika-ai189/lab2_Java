import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Меню лабораторной работы №2 (Вариант 1) ---");
            System.out.println("1. Задание 1.1 - Точка координат");
            System.out.println("2. Задание 2.1 - Линия (связанная Линия 3)");
            System.out.println("3. Задание 3.1 - Студент (ссылка и глубокая копия)");
            System.out.println("4. Задание 4.1 - Создаём Точку");
            System.out.println("5. Задание 4.2 - Создаём Линию (два конструктора)");
            System.out.println("6. Задание 5.3 - Длина Линии");
            System.out.println("0. Выход");
            System.out.print("Выберите задание: ");

            choice = readInt(scanner, "");
            if (choice < 0 || choice > 6) {
                System.out.println("Ошибка! Выберите от 0 до 6.");
                continue;
            }
            switch (choice) {
                case 1: task1_1(scanner); break;
                case 2: task2_1(scanner); break;
                case 3: task3_1(scanner); break;
                case 4: task4_1(scanner); break;
                case 5: task4_2(scanner); break;
                case 6: task5_3(scanner); break;
                case 0: System.out.println("\nДо свидания!"); break;
            }
        } while (choice != 0);
        scanner.close();
    }

    // ================= Задание 1.1 =================
    private static void task1_1(Scanner scanner) {
        System.out.println("\n=== Задание 1.1: Точка координат ===\n");
        Point p1 = readPoint(scanner, "--- Создание Точки 1 ---");
        Point p2 = readPoint(scanner, "\n--- Создание Точки 2 ---");
        Point p3 = readPoint(scanner, "\n--- Создание Точки 3 ---");
        System.out.println("\nСозданные точки:");
        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("Точка 3: " + p3);
    }

    // ================= Задание 2.1 =================
    private static void task2_1(Scanner scanner) {
        System.out.println("\n=== Задание 2.1: Линия ===\n");

        System.out.println("--- Создание Линии 1 (по условию {1;3} -> {23;8}) ---");
        Point l1s = readPoint(scanner, "Начало Линии 1:");
        Point l1e = readPoint(scanner, "Конец Линии 1:");
        Line line1 = new Line(l1s, l1e);

        System.out.println("\n--- Создание Линии 2 (по условию {5;10} -> {25;10}) ---");
        Point l2s = readPoint(scanner, "Начало Линии 2:");
        Point l2e = readPoint(scanner, "Конец Линии 2:");
        Line line2 = new Line(l2s, l2e);

        // Линия 3 ссылается на те же объекты Point, что начало Line1 и конец Line2
        Line line3 = new Line(l1s, l2e);

        System.out.println("\nПосле создания:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);

        System.out.println("\n--- Пункт 4: Изменение координат Линии 1 и Линии 2 ---");
        Point newL1s = readPoint(scanner, "Новые координаты для НАЧАЛА Линии 1:");
        l1s.setX(newL1s.getX());
        l1s.setY(newL1s.getY());

        Point newL2e = readPoint(scanner, "\nНовые координаты для КОНЦА Линии 2:");
        l2e.setX(newL2e.getX());
        l2e.setY(newL2e.getY());

        System.out.println("\nПосле изменения координат:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);
        System.out.println("\n   >> Пояснение:\n" +
                "   Линия 3 изменилась, потому что мы поменяли координаты\n" +
                "   тех же объектов Point, на которые она ссылается.");

        System.out.println("\n--- Пункт 5: Замена начала Линии 1 на НОВЫЙ объект Point ---");
        Point brandNewStart = readPoint(scanner, "Координаты для НОВОГО начала Линии 1:");
        line1.setStart(brandNewStart);

        System.out.println("\nПосле замены начала Линии 1:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3: " + line3);
        System.out.println("\n   >> Пояснение:\n" +
                "   Линия 3 НЕ изменилась, потому что мы создали НОВЫЙ объект Point\n" +
                "   и присвоили его Линии 1. Линия 3 продолжает ссылаться на старый объект.");
    }

    // ================= Задание 3.1 =================
    private static void task3_1(Scanner scanner) {
        System.out.println("\n=== Задание 3.1: Студент ===\n");

        Student vasya = readStudent(scanner, "--- Создание студента Васи (по условию 3, 4, 5) ---");
        System.out.println("1. Создан " + vasya);

        System.out.println("\n--- Создание студента Пети (копирование ССЫЛКИ на массив оценок Васи) ---");
        String petyaName = readString(scanner, "Введите имя студента: ");
        Student petya = new Student(petyaName);
        petya.setGrades(vasya.getGrades());
        System.out.println("2. Создан " + petya);

        if (vasya.getGrades().length == 0) {
            System.out.println("\n   >> У " + vasya.getName() + " нет оценок, менять нечего.");
        } else {
            int newGradeForPetya = readInt(scanner, "\nНа какое число заменить первую оценку " + petyaName + " (по условию 5)? ");
            petya.getGrades()[0] = newGradeForPetya;
            System.out.println("\n3. После изменения первой оценки Пети на " + newGradeForPetya + ":");
            System.out.println("   " + vasya);
            System.out.println("   " + petya);
            System.out.println("\n   >> Пояснение:\n" +
                    "   Оценки " + vasya.getName() + " тоже изменились!\n" +
                    "   Это произошло потому, что при petya.setGrades(vasya.getGrades())\n" +
                    "   мы передали ССЫЛКУ на один и тот же массив в памяти.");
        }

        System.out.println("\n--- Создание студента Андрея (глубокая копия массива) ---");
        String andreyName = readString(scanner, "Введите имя студента: ");
        Student andrey = new Student(andreyName);
        andrey.setGrades(Arrays.copyOf(vasya.getGrades(), vasya.getGrades().length));

        if (vasya.getGrades().length == 0) {
            System.out.println("\n   >> У " + vasya.getName() + " нет оценок, менять нечего.");
        } else {
            int newGradeForVasya = readInt(scanner, "\nНа какое число изменить первую оценку " + vasya.getName() + "? ");
            vasya.getGrades()[0] = newGradeForVasya;
            System.out.println("\n4. Создан " + andreyName + " (глубокая копия). Изменили оценку " + vasya.getName() + " на " + newGradeForVasya + ":");
            System.out.println("   " + vasya);
            System.out.println("   " + petya);
            System.out.println("   " + andrey);
            System.out.println("\n   >> Пояснение:\n" +
                    "   Оценки " + andreyName + " НЕ изменились, потому что мы создали\n" +
                    "   НОВЫЙ массив (Arrays.copyOf) и скопировали туда значения.\n" +
                    "   Теперь у " + vasya.getName() + " и " + andreyName + " разные массивы в памяти.");
        }
    }

    // ================= Задание 4.1 =================
    private static void task4_1(Scanner scanner) {
        System.out.println("\n=== Задание 4.1: Создаём Точку ===\n");
        System.out.println("Создана Точка 1: " + readPoint(scanner, "--- Создание Точки 1 (по условию 3;5) ---"));
        System.out.println("Создана Точка 2: " + readPoint(scanner, "\n--- Создание Точки 2 (по условию 25;6) ---"));
        System.out.println("Создана Точка 3: " + readPoint(scanner, "\n--- Создание Точки 3 (по условию 7;8) ---"));
        System.out.println("\n   >> Пояснение:\n" +
                "   Теперь создать точку можно только указав обе координаты.\n" +
                "   Конструктор по умолчанию (без параметров) закомментирован.\n" +
                "   Попытка написать \"new Point()\" вызовет ошибку компиляции.");
    }

    // ================= Задание 4.2 =================
    private static void task4_2(Scanner scanner) {
        System.out.println("\n=== Задание 4.2: Создаём Линию ===\n");

        System.out.println("--- Линия 1: через две Точки (конструктор Line(Point, Point)) ---");
        Point l1s = readPoint(scanner, "Начало Линии 1 (по условию {1;3}):");
        Point l1e = readPoint(scanner, "Конец Линии 1 (по условию {23;8}):");
        Line line1 = new Line(l1s, l1e);
        System.out.println("Линия 1: " + line1);

        System.out.println("\n--- Линия 2: через 4 числа (конструктор Line(x1, y1, x2, y2)) ---");
        double x1 = readDouble(scanner, "  X1 (по условию 5): ");
        double y1 = readDouble(scanner, "  Y1 (по условию 10): ");
        double x2 = readDouble(scanner, "  X2 (по условию 25): ");
        double y2 = readDouble(scanner, "  Y2 (по условию 10): ");
        Line line2 = new Line(x1, y1, x2, y2);
        System.out.println("Линия 2: " + line2);

        Line line3 = new Line(line1.getStart(), line2.getEnd());
        System.out.println("\nЛиния 3 (начало Линии 1, конец Линии 2): " + line3);

        System.out.println("\nПроверка связи: меняем координаты Линии 1 и Линии 2...");
        Point newStart1 = readPoint(scanner, "Новое начало Линии 1:");
        line1.getStart().setX(newStart1.getX());
        line1.getStart().setY(newStart1.getY());

        double newEnd2X = readDouble(scanner, "Новый X конца Линии 2: ");
        line2.getEnd().setX(newEnd2X);

        System.out.println("\nПосле изменения:");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3 (обновилась автоматически): " + line3);
    }

    // ================= Задание 5.3 =================
    private static void task5_3(Scanner scanner) {
        System.out.println("\n=== Задание 5.3: Длина Линии ===\n");
        System.out.println("По условию линия из {1;1} в {10;15}.");

        double x1 = readDouble(scanner, "X1 (по условию 1): ");
        double y1 = readDouble(scanner, "Y1 (по условию 1): ");
        double x2 = readDouble(scanner, "X2 (по условию 10): ");
        double y2 = readDouble(scanner, "Y2 (по условию 15): ");

        Line line = new Line(x1, y1, x2, y2);
        System.out.println("Линия: " + line);
        System.out.println("Длина линии (целое число): " + line.distance());
    }

    // ================= Вспомогательные методы ввода =================
    private static Point readPoint(Scanner scanner, String title) {
        System.out.println(title);
        double x = readDouble(scanner, "  Введите координату X: ");
        double y = readDouble(scanner, "  Введите координату Y: ");
        return new Point(x, y);
    }

    private static Student readStudent(Scanner scanner, String title) {
        System.out.println(title);
        String name = readString(scanner, "Введите имя студента: ");
        System.out.println("Введите оценки для " + name + ":");
        return new Student(name, readGrades(scanner));
    }

    private static String readString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) return input.trim();
            System.out.println("Ошибка! Ввод не может быть пустым.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) {
                    System.out.println("Ошибка! Ввод не может быть пустым.");
                    continue;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) {
                    System.out.println("Ошибка! Ввод не может быть пустым.");
                    continue;
                }
                return Double.parseDouble(input.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите числовое значение.");
            }
        }
    }

    private static int[] readGrades(Scanner scanner) {
        int count = readInt(scanner, "Введите количество оценок: ");
        while (count < 0) {
            System.out.println("Ошибка! Количество оценок не может быть отрицательным.");
            count = readInt(scanner, "Введите количество оценок: ");
        }
        if (count == 0) return new int[0];
        int[] grades = new int[count];
        for (int i = 0; i < count; i++) {
            int grade = readInt(scanner, "Введите оценку " + (i + 1) + ": ");
            while (grade < 2 || grade > 5) {
                System.out.println("Ошибка! Оценка должна быть от 2 до 5.");
                grade = readInt(scanner, "Введите оценку " + (i + 1) + ": ");
            }
            grades[i] = grade;
        }
        return grades;
    }
}
