package collectionsAndGenerics;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите строку чисел через пробел:");
        String input = scanner.nextLine();

        String[] numbersStr = input.split("\\s+");

        Set<Integer> uniqueNumbers = new HashSet<>();

        for (String numStr : numbersStr) {
            if (!numStr.isEmpty()) {
                uniqueNumbers.add(Integer.parseInt(numStr));
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Результат: ");
        sb.append(uniqueNumbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")));

        System.out.println(sb.toString());

        System.out.println("Результат: " + uniqueNumbers);
    }
}
