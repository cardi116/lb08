import java.io.*;
import java.util.ArrayList;

public class Example2 {
    public static void main(String[] args) {
        // Имена файлов
        String sourceFile = "source_data.dat";
        String resultFile = "filtered_data.txt";

        try {
            // ===== 1. СОЗДАНИЕ И ЗАПИСЬ ИСХОДНОГО ФАЙЛА =====
            System.out.println("1. Создание исходного файла...");
            try (DataOutputStream dos = new DataOutputStream(
                    new BufferedOutputStream(
                            new FileOutputStream(sourceFile)))) {

                // Записываем две строки в формате UTF-8
                dos.writeUTF("Первая строка текста");
                dos.writeUTF("Вторая строка для копирования");

                // Записываем 5 чисел типа double
                double[] numbers = {3.14, -2.5, 7.8, -1.0, 0.0};
                for (double num : numbers) {
                    dos.writeDouble(num);
                }
                System.out.println("   Исходный файл создан: " + sourceFile);
            }

            // ===== 2. ЧТЕНИЕ, ФИЛЬТРАЦИЯ И ЗАПИСЬ РЕЗУЛЬТАТА =====
            System.out.println("\n2. Фильтрация данных...");
            ArrayList<Double> positiveNumbers = new ArrayList<>();
            String secondLine = "";

            try (DataInputStream dis = new DataInputStream(
                    new BufferedInputStream(
                            new FileInputStream(sourceFile)))) {

                // Читаем первую строку (пропускаем)
                dis.readUTF();

                // Читаем вторую строку (сохраняем)
                secondLine = dis.readUTF();

                // Читаем 5 чисел double
                for (int i = 0; i < 5; i++) {
                    double num = dis.readDouble();
                    if (num > 0) {
                        positiveNumbers.add(num);
                    }
                }
            }

            // ===== 3. ЗАПИСЬ РЕЗУЛЬТАТОВ В ТЕКСТОВЫЙ ФАЙЛ =====
            try (PrintWriter writer = new PrintWriter(
                    new BufferedWriter(
                            new FileWriter(resultFile)))) {

                writer.println("Отфильтрованные данные:");
                writer.println("------------------------");
                writer.println("Вторая строка: \"" + secondLine + "\"");
                writer.println("\nПоложительные числа:");

                if (positiveNumbers.isEmpty()) {
                    writer.println("   (положительных чисел нет)");
                } else {
                    for (double num : positiveNumbers) {
                        writer.printf("   %.2f%n", num);
                    }
                }

                System.out.println("   Результат записан в файл: " + resultFile);
            }

            // ===== 4. ВЫВОД РЕЗУЛЬТАТОВ НА ЭКРАН =====
            System.out.println("\n3. Содержимое результирующего файла:");
            System.out.println("-----------------------------------");
            try (BufferedReader reader = new BufferedReader(
                    new FileReader(resultFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
            e.printStackTrace();
        }
    }
}