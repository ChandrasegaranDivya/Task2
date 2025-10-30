import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Option 1: Celsius to Fahrenheit ");
        System.out.println("Option 2: Fahrenheit to celsius");
        System.out.println("Choice your Option: ");
        int choice= scanner.nextInt();

        System.out.print("Enter temperature: ");
        double temperature= scanner.nextDouble();

        double result;

        if(choice==1){
            result=(temperature * 9 / 5) + 32;
            System.out.println("Temperature: "+temperature+" Result(Fahrenheit):"+result);
        } else if (choice==2) {
            result=(temperature - 32) * 5 / 9;
            System.out.println("Temperature: "+temperature+" Result(celsius):"+result);
        }
        else{
            System.out.println("Invalid Choice...");
        }

scanner.close();
    }
}
