import java.util.Scanner;
public class AreaCirculo {

    public static void main(String[] args) {

        
        Scanner sc = new Scanner(System.in);

        final double PI = 3.1416;

        System.out.println("Ingrese el radio del circulo");
        double radio = sc.nextDouble();

        double area = PI * (radio * radio);

        System.out.println("El area del circulo es: " + area);

        sc.close();
        

    }
}