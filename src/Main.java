import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: ejercicio1(); break;
                case 2: ejercicio2(); break;
                case 3: ejercicio3(); break;
                case 4: ejercicio4(); break;
                case 5: ejercicio5(); break;
                case 6: ejercicio6(); break;
                case 7: ejercicio7(); break;
                case 8: ejercicio8(); break;
                case 9: ejercicio9(); break;
                case 10: ejercicio10(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    public static void mostrarMenu() {
        System.out.println("\n--- MENÚ EJERCICIOS ---");
        System.out.println("1. Número positivo/negativo");
        System.out.println("2. Mayor de edad");
        System.out.println("3. Calculadora");
        System.out.println("4. Contar 1-10");
        System.out.println("5. Suma hasta N");
        System.out.println("6. Validar positivo");
        System.out.println("7. Menú simple");
        System.out.println("8. Tabla multiplicar");
        System.out.println("9. Pares e impares");
        System.out.println("10. Adivinar número");
        System.out.println("0. Salir");
        System.out.print("Elige: ");
    }

    // 1
    public static void ejercicio1() {
        System.out.print("Introduce un número: ");
        int n = sc.nextInt();

        if (n > 0) System.out.println("Positivo");
        else if (n < 0) System.out.println("Negativo");
        else System.out.println("Cero");
    }

    // 2️
    public static void ejercicio2() {
        System.out.print("Introduce edad: ");
        int edad = sc.nextInt();

        if (edad >= 18) System.out.println("Mayor de edad");
        else System.out.println("Menor de edad");
    }

    // 3️
    public static void ejercicio3() {
        System.out.print("Número 1: ");
        double a = sc.nextDouble();
        System.out.print("Número 2: ");
        double b = sc.nextDouble();
        System.out.print("Operación (+ - * /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+': System.out.println("Resultado: " + (a + b)); break;
            case '-': System.out.println("Resultado: " + (a - b)); break;
            case '*': System.out.println("Resultado: " + (a * b)); break;
            case '/':
                if (b != 0) System.out.println("Resultado: " + (a / b));
                else System.out.println("Error: división por 0");
                break;
            default: System.out.println("Operación inválida");
        }
    }

    // 4️
    public static void ejercicio4() {
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // 5️
    public static void ejercicio5() {
        System.out.print("Introduce N: ");
        int n = sc.nextInt();
        int suma = 0;

        for (int i = 1; i <= n; i++) {
            suma += i;
        }

        System.out.println("Suma: " + suma);
    }

    // 6️
    public static void ejercicio6() {
        int n;
        System.out.print("Introduce número positivo: ");
        n = sc.nextInt();

        while (n <= 0) {
            System.out.print("Error. Introduce positivo: ");
            n = sc.nextInt();
        }

        System.out.println("Correcto: " + n);
    }

    // 7️
    public static void ejercicio7() {
        int opcion;

        do {
            System.out.println("\n1. Saludar");
            System.out.println("2. Número aleatorio");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Hola!");
                    break;
                case 2:
                    int num = (int)(Math.random() * 100) + 1;
                    System.out.println("Número: " + num);
                    break;
            }

        } while (opcion != 0);
    }

    // 8️
    public static void ejercicio8() {
        System.out.print("Número: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // 9️
    public static void ejercicio9() {
        int n, pares = 0, impares = 0;

        System.out.println("Introduce números (0 para salir):");
        n = sc.nextInt();

        while (n != 0) {
            if (n % 2 == 0) pares++;
            else impares++;

            n = sc.nextInt();
        }

        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
    }

    // 10
    public static void ejercicio10() {
        int secreto = (int)(Math.random() * 100) + 1;
        int intento;

        System.out.print("Adivina (1-100): ");
        intento = sc.nextInt();

        while (intento != secreto) {
            if (intento < secreto) {
                System.out.println("Mayor");
            } else {
                System.out.println("Menor");
            }

            intento = sc.nextInt();
        }

        System.out.println("¡Correcto!");
    }
}