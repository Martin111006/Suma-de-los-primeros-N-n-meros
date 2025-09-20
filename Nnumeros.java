import java.util.Scanner;

public class SumaNatural {
    
    public static int calcularSuma(int valor) {
        if (valor == 0) {
            return 0;
        } else {
            return valor + calcularSuma(valor - 1);
        }
    }

    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        
        System.out.print("Escribe el número que deseas: ");
        int numeroIngresado = escaner.nextInt();
        
        int resultado = calcularSuma(numeroIngresado);
        System.out.println("La suma recursiva es: " + resultado);
        
    }
}
