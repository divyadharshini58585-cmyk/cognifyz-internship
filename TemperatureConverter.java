import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TEMPERATURE CONVERTER =====");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = sc.nextDouble();

        double result;

        if (choice == 1) {

            result = (temperature * 9 / 5) + 32;

            System.out.println(
                temperature + " Celsius = " + result + " Fahrenheit"
            );

        } else if (choice == 2) {

            result = (temperature - 32) * 5 / 9;

            System.out.println(
                temperature + " Fahrenheit = " + result + " Celsius"
            );

        } else {

            System.out.println("Invalid choice!");

        }

        sc.close();
    }
}