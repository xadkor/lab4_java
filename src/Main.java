import java.util.*;
import java.util.function.*;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final GenericMethods GM = new GenericMethods();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       ЛАБОРАТОРНАЯ РАБОТА №4");
        System.out.println("             Вариант 5");
        System.out.println("======================================");

        while (true) {
            System.out.println("\nГЛАВНОЕ МЕНЮ");
            System.out.println("1. Задание 1.1 — Обобщённая коробка");
            System.out.println("2. Задание 1.2 — Без null");
            System.out.println("3. Задание 2.3 — Начало отсчёта");
            System.out.println("4. Задание 3.1 — Функция");
            System.out.println("5. Задание 3.2 — Фильтр");
            System.out.println("6. Задание 3.3 — Сокращение");
            System.out.println("7. Задание 3.4 — Коллекционирование");
            System.out.println("0. Выход");

            int choice = readInt("Выбери пункт: ");
            try {
                switch (choice) {
                    case 1 -> task11();
                    case 2 -> task12();
                    case 3 -> task23();
                    case 4 -> task31();
                    case 5 -> task32();
                    case 6 -> task33();
                    case 7 -> task34();
                    case 0 -> {
                        System.out.println("Работа программы завершена. Пока!");
                        return;
                    }
                    default -> System.out.println("Такого пункта нет. Выбери от 0 до 7.");
                }
            } catch (IllegalStateException | IllegalArgumentException ex) {
                System.out.println("Ошибка: " + ex.getMessage());
            }
        }
    }

    private static void task11() {
        System.out.println("\n--- Задание 1.1: Обобщённая коробка ---");
        int number = readInt("Введи целое число для коробки: ");
        Box<Integer> box = new Box<>();
        box.put(number);
        System.out.println(box);
        takeFromBox(box);
        System.out.println("После извлечения: " + box);
    }

    private static void takeFromBox(Box<Integer> box) {
        Integer value = box.get();
        System.out.println("Извлечённое значение: " + value);
    }

    private static void task12() {
        System.out.println("\n--- Задание 1.2: Без null ---");
        int alternativeZero = readInt("Альтернатива для null (по заданию 0): ");
        Storage<Integer> emptyNumber = new Storage<>(null);
        System.out.println("Числовое хранилище с null: " + emptyNumber.getValue(alternativeZero));

        int storedNumber = readInt("Введи число для второго хранилища (по заданию 99): ");
        int alternativeMinusOne = readInt("Альтернатива для второго хранилища (по заданию -1): ");
        Storage<Integer> numberStorage = new Storage<>(storedNumber);
        System.out.println("Числовое хранилище: " + numberStorage.getValue(alternativeMinusOne));

        String alternativeDefault = readLine("Альтернатива для null (по заданию default): ");
        Storage<String> emptyString = new Storage<>(null);
        System.out.println("Строковое хранилище с null: " + emptyString.getValue(alternativeDefault));

        String storedText = readLine("Введи строку для четвёртого хранилища (по заданию hello): ");
        String alternativeHello = readLine("Альтернатива для четвёртого хранилища (по заданию hello world): ");
        Storage<String> textStorage = new Storage<>(storedText);
        System.out.println("Строковое хранилище: " + textStorage.getValue(alternativeHello));
    }

    private static void task23() {
        System.out.println("\n--- Задание 2.3: Начало отсчёта ---");
        System.out.println("Выбери параметризацию коробки: 1 — Box<Point3D>, 2 — Box<Object>");
        int type = readInt("Твой выбор: ");
        if (type != 1 && type != 2) {
            System.out.println("Нужно выбрать 1 или 2.");
            return;
        }

        Point3D point = new Point3D(
            readInt("Координата X: "),
            readInt("Координата Y: "),
            readInt("Координата Z: ")
        );
        Task23 task = new Task23();

        if (type == 1) {
            Box<Point3D> box = new Box<>();
            task.putOrigin(box, point);
            System.out.println("Точка помещена в Box<Point3D>: " + box.get());
        } else {
            Box<Object> box = new Box<>();
            task.putOrigin(box, point);
            System.out.println("Точка помещена в Box<Object>: " + box.get());
        }
    }

    private static void task31() {
        System.out.println("\n--- Задание 3.1: Функция ---");

        List<String> words = readWords("Введи 3 строки (qwerty, asdfg, zx — пример): ", 3);
        System.out.println("Длины строк: " + GM.apply(words, String::length));

        List<Integer> numbers = readIntList("Введи 3 целых числа (например 1 -3 7): ", 3);
        System.out.println("Модули чисел: " + GM.apply(numbers, Math::abs));

        int count = readInt("Сколько массивов целых чисел создать? ");
        count = positiveCount(count);
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int size = positiveCount(readInt("Количество элементов в массиве №" + (i + 1) + ": "));
            arrays.add(readIntArray(size));
        }
        List<Integer> maxima = GM.apply(arrays, array -> {
            int max = array[0];
            for (int v : array) if (v > max) max = v;
            return max;
        });
        System.out.println("Максимумы массивов: " + maxima);
    }

    private static void task32() {
        System.out.println("\n--- Задание 3.2: Фильтр ---");
        List<String> words = readWords("Введи 3 строки: ", 3);
        System.out.println("Строки длиной не менее 3 символов: " +
            GM.filter(words, word -> word.length() >= 3));

        List<Integer> numbers = readIntList("Введи 3 целых числа: ", 3);
        System.out.println("Неположительные элементы: " +
            GM.filter(numbers, value -> value <= 0));

        int count = positiveCount(readInt("Сколько массивов создать? "));
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int size = positiveCount(readInt("Размер массива №" + (i + 1) + ": "));
            arrays.add(readIntArray(size));
        }
        List<int[]> onlyWithoutPositive = GM.filter(arrays, array -> {
            for (int value : array) if (value > 0) return false;
            return true;
        });
        System.out.println("Массивы без положительных элементов:");
        for (int[] array : onlyWithoutPositive) System.out.println(Arrays.toString(array));
    }

    private static void task33() {
        System.out.println("\n--- Задание 3.3: Сокращение ---");
        List<String> words = readWords("Введи 3 строки: ", 3);
        String joined = GM.reduce(words, "", (a, b) -> a + b);
        System.out.println("Объединённая строка: " + joined);

        List<Integer> numbers = readIntList("Введи 3 целых числа: ", 3);
        int sum = GM.reduce(numbers, 0, Integer::sum);
        System.out.println("Сумма чисел: " + sum);

        int listsCount = positiveCount(readInt("Сколько вложенных списков создать? "));
        List<List<Integer>> nested = new ArrayList<>();
        for (int i = 0; i < listsCount; i++) {
            int size = readInt("Количество чисел во вложенном списке №" + (i + 1) + ": ");
            if (size < 0) {
                System.out.println("Отрицательный размер заменён на 0.");
                size = 0;
            }
            nested.add(readIntList("Введи " + size + " чисел: ", size));
        }
        // Сначала преобразуем каждый вложенный список в его размер.
        // Получаем, например, [2, 3, 1] для структуры [[10, 20], [30, 40, 50], [60]].
        List<Integer> sizes = GM.apply(nested, List::size);

        // Затем складываем размеры. Это и есть общее количество элементов,
        // а не сумма самих чисел, которые находятся во вложенных списках.
        int total = GM.reduce(sizes, 0, Integer::sum);
        System.out.println("Общее количество элементов во вложенных списках: " + total);

        // Проверяем требование задания для пустого списка:
        // reduce возвращает начальное значение 0 и не выбрасывает ошибку.
        List<Integer> empty = new ArrayList<>();
        System.out.println("Проверка пустого списка (начальное значение 0): " +
            GM.reduce(empty, 0, Integer::sum));
    }

    private static void task34() {
        System.out.println("\n--- Задание 3.4: Коллекционирование ---");

        List<Integer> numbers = readIntList("Введи 3 числа для разделения на положительные и отрицательные: ", 3);
        List<List<Integer>> separated = GM.collect(numbers,
            () -> {
                List<List<Integer>> result = new ArrayList<>();
                result.add(new ArrayList<>()); // положительные
                result.add(new ArrayList<>()); // отрицательные
                return result;
            },
            (result, value) -> {
                if (value > 0) result.get(0).add(value);
                else if (value < 0) result.get(1).add(value);
            });
        System.out.println("Положительные: " + separated.get(0));
        System.out.println("Отрицательные: " + separated.get(1));

        List<String> words = readWords("Введи 4 строки для группировки по длине: ", 4);
        List<List<String>> groupedByLength = GM.collect(words, ArrayList::new,
            (groups, word) -> {
                List<String> matchingGroup = null;

                // Ищем группу, в которой строки имеют такую же длину.
                for (List<String> group : groups) {
                    if (group.get(0).length() == word.length()) {
                        matchingGroup = group;
                        break;
                    }
                }

                // Если подходящей группы нет, создаём новую.
                if (matchingGroup == null) {
                    matchingGroup = new ArrayList<>();
                    groups.add(matchingGroup);
                }

                matchingGroup.add(word);
            });
        System.out.println("Группировка по длине: " + groupedByLength);

        List<String> duplicates = readWords("Введи 4 строки (повторы будут удалены): ", 4);
        Set<String> unique = GM.collect(duplicates, LinkedHashSet::new, Set::add);
        System.out.println("Множество уникальных строк: " + unique);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SC.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка ввода. Введи целое число.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }

    private static int positiveCount(int value) {
        while (value <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            value = readInt("Повтори ввод: ");
        }
        return value;
    }

    private static List<String> readWords(String prompt, int count) {
        List<String> result = new ArrayList<>();
        System.out.println(prompt);
        for (int i = 0; i < count; i++) {
            result.add(readLine("Строка №" + (i + 1) + ": "));
        }
        return result;
    }

    private static List<Integer> readIntList(String prompt, int count) {
        List<Integer> result = new ArrayList<>();
        System.out.println(prompt);
        for (int i = 0; i < count; i++) {
            result.add(readInt("Число №" + (i + 1) + ": "));
        }
        return result;
    }

    private static int[] readIntArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readInt("Элемент №" + (i + 1) + ": ");
        }
        return array;
    }
}
