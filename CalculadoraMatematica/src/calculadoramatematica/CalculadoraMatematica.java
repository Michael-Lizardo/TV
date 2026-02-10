/*
 * Aplicación de consola que permite realizar operaciones matemáticas básicas.
 * Utiliza estructuras de control, métodos y entrada de datos por teclado.
 */
package calculadoramatematica;

import java.util.Scanner;

/**
 * Clase principal CalculadoraMatematica
 * Contiene el método main y los métodos para las operaciones matemáticas.
 * 
 * @author Michael Arialdis Lizardo Fernandez
 * Matricula 2025-1078
 */
public class CalculadoraMatematica {

    /**
     * Método principal del programa.
     * Aquí inicia la ejecución, se muestra el menú y se leen los datos del usuario.
     */
    public static void main(String[] args) {

        // Objeto Scanner para leer datos desde el teclado
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CALCULADORA MATEMATICA =====");

        // Declaración de variables
        int num1;
        int num2;
        double resultado;
        int opcion;

        // Ciclo que se repite hasta que el usuario elija salir
        do {
            System.out.println("\n1) Suma");
            System.out.println("2) Resta");
            System.out.println("3) Multiplicacion");
            System.out.println("4) Division");
            System.out.println("5) Salir");
            System.out.print("Ingrese la opcion: ");

            opcion = sc.nextInt();

            // Estructura de selección para elegir la operación
            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el primer numero: ");
                    num1 = sc.nextInt();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = sc.nextInt();

                    resultado = sumar(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 2:
                    System.out.print("Ingrese el primer numero: ");
                    num1 = sc.nextInt();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = sc.nextInt();

                    resultado = restar(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 3:
                    System.out.print("Ingrese el primer numero: ");
                    num1 = sc.nextInt();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = sc.nextInt();

                    resultado = multiplicacion(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 4:
                    System.out.print("Ingrese el primer numero: ");
                    num1 = sc.nextInt();
                    System.out.print("Ingrese el segundo numero: ");
                    num2 = sc.nextInt();

                    resultado = division(num1, num2);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }

        } while (opcion != 5);

        // Cierre del Scanner
        sc.close();
    }

    /**
     * Método que realiza la suma de dos números.
     * @param num1 primer número
     * @param num2 segundo número
     * @return resultado de la suma
     */
    public static double sumar(double num1, double num2) {
        return num1 + num2;
    }

    /**
     * Método que realiza la resta de dos números.
     * @param num1 primer número
     * @param num2 segundo número
     * @return resultado de la resta
     */
    public static double restar(double num1, double num2) {
        return num1 - num2;
    }

    /**
     * Método que realiza la multiplicación de dos números.
     * @param num1 primer número
     * @param num2 segundo número
     * @return resultado de la multiplicación
     */
    public static double multiplicacion(double num1, double num2) {
        return num1 * num2;
    }

    /**
     * Método que realiza la división de dos números.
     * Valida que el divisor no sea cero.
     * @param num1 dividendo
     * @param num2 divisor
     * @return resultado de la división
     */
    public static double division(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("No se puede dividir entre cero.");
            return 0;
        }
        return num1 / num2;
    }
}
