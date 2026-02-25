import java.util.Scanner;

public class tarea_2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // EJERCICIO 1: Comparar dos números
        
        System.out.println(" Ejercicio 1: Comparar dos números");
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();

        if (num1 > num2) {
            System.out.println("El número mayor es: " + num1);
        } else if (num2 > num1) {
            System.out.println("El número mayor es: " + num2);
        } else {
            System.out.println("Los dos números son iguales.");
        }

        System.out.println(); // un espacio entre ejercicio :D

        // EJERCICIO 2: Compra de frutas con descuento

        System.out.println("Ejercicio 2: Compra de frutas");
        int precioManzana = 2500;
        int precioAguacate = 6000;
        int precioMango = 4500;

        System.out.print("Ingrese la cantidad de manzanas: ");
        int manzanas = scanner.nextInt();
        System.out.print("Ingrese la cantidad de aguacates: ");
        int aguacates = scanner.nextInt();
        System.out.print("Ingrese la cantidad de mangos: ");
        int mangos = scanner.nextInt();

        double totalCompra = (manzanas * precioManzana) +
                             (aguacates * precioAguacate) +
                             (mangos * precioMango);

        if (totalCompra > 30000) {
            double descuento = totalCompra * 0.10;
            totalCompra -= descuento;
            System.out.println("Se aplicó un descuento del 10%.");
        }

        System.out.println("El valor final de la compra es: $" + totalCompra);

        System.out.println();

        
        // EJERCICIO 3: Nota del estudiante según puntos
        
        System.out.println("Ejercicio 3: Nota del estudiante ");
        System.out.print("Ingrese el número de puntos correctos (0-10): ");
        int puntos = scanner.nextInt();

        if (puntos >= 0 && puntos <= 3) {
            System.out.println("Nota: Insuficiente");
        } else if (puntos >= 4 && puntos <= 6) {
            System.out.println("Nota: Bajo");
        } else if (puntos >= 7 && puntos <= 8) {
            System.out.println("Nota: Suficiente");
        } else if (puntos == 9) {
            System.out.println("Nota: Notable");
        } else if (puntos == 10) {
            System.out.println("Nota: Sobresaliente");
        } else {
            System.out.println("Puntaje inválido. Debe ser entre 0 y 10.");
        }

        System.out.println(); 

        
        // EJERCICIO 4: Número par o impar
        
        System.out.println(" Ejercicio 4: Par o impar");

        for (int i = 1; i <= 8; i++) {
            System.out.print("Ingrese el número #" + i + ": ");
            int n = scanner.nextInt();

            if (n % 2 == 0) {
                System.out.println("El número " + n + " es par.");
            } else {
                System.out.println("El número " + n + " es impar.");
            }
        }

        System.out.println();

        
        // EJERCICIO 5: Promedio hasta número negativo
        
        System.out.println("Ejercicio 5: Promedio de números ingresados ");
        int suma = 0;
        int contador = 0;

        while (true) {
            System.out.print("Ingrese un número (negativo para terminar): ");
            int valor = scanner.nextInt();

            if (valor < 0) {
                break;
            }

            suma += valor;
            contador++;
        }

        if (contador > 0) {
            double promedio = (double) suma / contador;
            System.out.println("El promedio de los números ingresados es: " + promedio);
        } else {
            System.out.println("No se ingresaron números válidos para calcular promedio.");
        }

        scanner.close();
        System.out.println("\n¡Programa terminado!");
    }
}
