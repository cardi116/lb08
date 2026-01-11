import java.io.*;
import java.util.regex.Pattern;

    public class Example3  {
        // Паттерн для проверки, начинается ли слово с согласной буквы (русский алфавит)
        private static final Pattern CONSONANT_PATTERN =
                Pattern.compile("^[бвгджзйклмнпрстфхцчшщБВГДЖЗЙКЛМНПРСТФХЦЧШЩ].*");

        public static void main(String[] args) {
            // Имена файлов
            String inputFile = "input_text.txt";
            String outputFile = "filtered_words.txt";

            // ===== 1. ПОДГОТОВКА ТЕКСТОВОГО ФАЙЛА С ПРОИЗВЕДЕНИЕМ =====
            System.out.println("1. Подготовка исходного файла с текстом...");
            String[] classicText = {
                    "У лукоморья дуб зелёный,",
                    "Златая цепь на дубе том:",
                    "И днём и ночью кот учёный",
                    "Всё ходит по цепи кругом;",
                    "Идёт направо — песнь заводит,",
                    "Налево — сказку говорит."
            };

            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(inputFile))) {
                for (String line : classicText) {
                    writer.write(line);
                    writer.newLine();
                }
                System.out.println("   Файл создан: " + inputFile);
            } catch (IOException e) {
                System.err.println("Ошибка при создании файла: " + e.getMessage());
                return;
            }

            // ===== 2. ОБРАБОТКА ТЕКСТА И ФИЛЬТРАЦИЯ СЛОВ =====
            System.out.println("\n2. Обработка текста и фильтрация слов...");

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(inputFile));
                 PrintWriter writer = new PrintWriter(
                         new BufferedWriter(
                                 new FileWriter(outputFile)))) {

                int lineNumber = 0;
                String line;

                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    int wordCount = 0;

                    // Разделяем строку на слова
                    String[] words = line.split("[\\s\\p{Punct}]+");

                    // Проверяем каждое слово
                    StringBuilder filteredWords = new StringBuilder();
                    for (String word : words) {
                        if (!word.isEmpty() && CONSONANT_PATTERN.matcher(word).matches()) {
                            if (filteredWords.length() > 0) {
                                filteredWords.append(", ");
                            }
                            filteredWords.append(word);
                            wordCount++;
                        }
                    }

                    // Записываем результат, если найдены подходящие слова
                    if (wordCount > 0) {
                        writer.printf("Строка %d (слов: %d):%n", lineNumber, wordCount);
                        writer.println("  " + filteredWords.toString());
                        writer.println();  // пустая строка для разделения
                    }
                }

                System.out.println("   Результат записан в файл: " + outputFile);

            } catch (IOException e) {
                System.err.println("Ошибка при обработке файлов: " + e.getMessage());
                return;
            }

            // ===== 3. ВЫВОД РЕЗУЛЬТАТОВ НА ЭКРАН =====
            System.out.println("\n3. Содержимое результирующего файла:");
            System.out.println("-----------------------------------");

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(outputFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.err.println("Ошибка при чтении результата: " + e.getMessage());
            }
        }
    }

