import java.util.Scanner;
public class convertendoGraus {
    public static void main(String[] args) {
        double celsius, fahrenheit;

             Scanner leitor = new Scanner (System.in);
    
        System.out.println("Digite a temperatura em Celsius: ");
        celsius = leitor.nextDouble();

        fahrenheit = (celsius * 9/5) + 32;

        System.out.printf("A temperatura em Fahrenheit é: %.2f%n", fahrenheit);
    }
}
