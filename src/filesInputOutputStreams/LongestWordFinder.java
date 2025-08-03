package filesInputOutputStreams;

import java.io.*;

public class LongestWordFinder {
    public static void main(String[] args) {
        String inputFileName = "C:\\romeo-and-juliet.txt";
        String outputFileName = "longest-word.txt";
        String longestWord = "";
        StringBuilder text = new StringBuilder();
        boolean success = false;

        try (FileReader fr = new FileReader(inputFileName)) {
            int i;
            // Читаем файл посимвольно
            while ((i = fr.read()) != -1) {
                text.append((char) i);
            }
            success = true;
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
            return;
        }

        String[] words = text.toString().split("\\W+");

        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        try (FileWriter fw = new FileWriter(outputFileName)) {
            fw.write("Самое длинное слово: " + longestWord + "\n");
            fw.write("Длина слова: " + longestWord.length());
            System.out.println("Результат записан в файл " + outputFileName);
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}
