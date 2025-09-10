import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputCollector {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> allergies = new ArrayList<>();

        System.out.println("Enter allergies one by one. Press 'q' to quit.");
        String input = "";
        allergies = collectInputsRecursive(scanner, allergies);

        System.out.println("\n--- Collected Allergies ---");
        for (String allergy : allergies) {
            System.out.println("- " + allergy);
        }
        scanner.close();
    }

    public static List<String> collectInputsRecursive(Scanner sc, List<String> currentList) {
        String userInput = sc.nextLine();
        if ("q".equalsIgnoreCase(userInput)) {
            return currentList;
        }
        if (!userInput.isEmpty()) {
            currentList.add(userInput);
        }
        return collectInputsRecursive(sc, currentList);
    }
}