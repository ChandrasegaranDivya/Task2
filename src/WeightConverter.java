import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Option 1: Kilograms to Pounds");
        System.out.println("Option 2: Pounds to Kilograms");
        System.out.print("Choose option: ");
        int choice = input.nextInt();

        System.out.print("Enter weight: ");
        double weight = input.nextDouble();
        double result;

        if (choice == 1) {
            result = weight * 2.20462;
            System.out.printf("%.2f kg = %.2f lbs%n", weight, result);
        } else if (choice == 2) {
            result = weight / 2.20462;
            System.out.printf("%.2f lbs = %.2f kg%n", weight, result);
        } else {
            System.out.println("Invalid choice.");
        }

        input.close();
    }
}
