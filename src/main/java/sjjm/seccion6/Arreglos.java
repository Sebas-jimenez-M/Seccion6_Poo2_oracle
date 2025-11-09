/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sjjm.seccion6;

import java.util.Scanner;

/**
 *
 * @author sebai
 */
public class Arreglos {
    // Dimensiones de las matrices (constantes)
    private static final int FILAS = 2;
    private static final int COLUMNAS = 3;

    // Scanner para leer la entrada del usuario
    private static Scanner sc = new Scanner(System.in);

    // ------------------------------------------------------------------
    // --- MÉTODO PRINCIPAL (Lógica del Menú) ---
    // ------------------------------------------------------------------
    public static void main(String[] args) {

        // Ahora A y B son 'objetos' de tipo Matriz
        Matriz A = null;
        Matriz B = null;
        Matriz resultado; // Para guardar los resultados
        char opcion;
        boolean continuar = true;

        System.out.println("--- Calculadora Simple de Matrices 2x3 ---");

        while (continuar) {

            mostrarMenu();
            System.out.print("Elige una opción (a-f): ");
            opcion = sc.next().toLowerCase().charAt(0);

            switch (opcion) {
                case 'a':
                    // Le pedimos a la clase Matriz que cree una nueva matriz
                    A = Matriz.ingresarMatriz(sc, "A", FILAS, COLUMNAS);
                    System.out.println("✅ Matriz A lista.");
                    break;
                case 'b':
                    B = Matriz.ingresarMatriz(sc, "B", FILAS, COLUMNAS);
                    System.out.println("✅ Matriz B lista.");
                    break;
                case 'c': // Suma
                    if (A != null && B != null) {
                        // Le decimos al objeto A que se sume con el objeto B
                        resultado = A.sumar(B);
                        // Le decimos al objeto 'resultado' que se muestre
                        resultado.mostrar("A + B");
                    } else {
                        System.out.println("🛑 Ingresa A y B primero.");
                    }
                    break;
                case 'd': // Resta
                    if (A != null && B != null) {
                        // Le decimos al objeto A que se reste con el objeto B
                        resultado = A.restar(B);
                        resultado.mostrar("A - B");
                    } else {
                        System.out.println("🛑 Ingresa A y B primero.");
                    }
                    break;
                case 'e':
                    // Advertencia simple de multiplicación no válida
                    System.out.println("🛑 Multiplicación A*B: Las dimensiones (2x3 * 2x3) no permiten esta operación.");
                    break;
                case 'f':
                    System.out.println("👋 Programa finalizado.");
                    continuar = false;
                    break;
                default:
                    System.out.println("⚠️ Opción inválida.");
            }
        }
        sc.close();
    }

    // Módulo: Mostrar el menú (sigue siendo parte de la lógica principal)
    public static void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("a. Ingresar Arreglo A");
        System.out.println("b. Ingresar Arreglo B");
        System.out.println("c. Mostrar A + B (Suma)");
        System.out.println("d. Mostrar A - B (Resta)");
        System.out.println("e. Mostrar A * B (Multiplicación)");
        System.out.println("f. Salir");
        System.out.println("------------");
    }
}

// --- CLASE DE ENTIDAD: REPRESENTA UNA MATRIZ ---
// (No es 'public' para poder estar en el mismo archivo que la clase principal)

class Matriz {

    // Atributos: Los datos y dimensiones son 'privados' de cada objeto Matriz
    private int[][] datos;
    private int filas;
    private int columnas;

    // Constructor: Se usa para crear (instanciar) un nuevo objeto Matriz
    public Matriz(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        // Se inicializa el arreglo de datos con las dimensiones dadas
        this.datos = new int[filas][columnas];
    }

    // --- MÉTODOS DE LA MATRIZ ---
    // (Comportamientos que la matriz puede realizar)

    // Módulo 1: Ingresar los valores (Método 'static' o "de fábrica")
    // Se llama desde la clase (Matriz.ingresarMatriz(...))
    public static Matriz ingresarMatriz(Scanner sc, String nombre, int filas, int columnas) {
        // 1. Crea una nueva instancia de Matriz
        Matriz nueva = new Matriz(filas, columnas);
        
        System.out.println("\nIngresando Matriz " + nombre + " (" + filas + "x" + columnas + "):");

        // 2. Rellena los datos de 'esa' nueva matriz
        for (int i = 0; i < nueva.filas; i++) {
            for (int j = 0; j < nueva.columnas; j++) {
                System.out.print("Valor [" + i + "][" + j + "]: ");
                // Asigna el valor dentro del objeto 'nueva'
                nueva.datos[i][j] = sc.nextInt();
            }
        }
        // 3. Devuelve el objeto Matriz ya relleno
        return nueva;
    }

    // Módulo 2: Sumar (Método 'de instancia')
    // Se llama desde un objeto existente (ej: A.sumar(B))
    public Matriz sumar(Matriz otra) {
        // Crea una matriz resultado vacía
        Matriz resultado = new Matriz(this.filas, this.columnas);

        for (int i = 0; i < this.filas; i++) {
            for (int j = 0; j < this.columnas; j++) {
                // Suma los datos de 'this' (A) con los datos de 'otra' (B)
                resultado.datos[i][j] = this.datos[i][j] + otra.datos[i][j];
            }
        }
        return resultado;
    }

    // Módulo 3: Restar (Método 'de instancia')
    public Matriz restar(Matriz otra) {
        Matriz resultado = new Matriz(this.filas, this.columnas);

        for (int i = 0; i < this.filas; i++) {
            for (int j = 0; j < this.columnas; j++) {
                // Resta los datos de 'this' (A) menos los datos de 'otra' (B)
                resultado.datos[i][j] = this.datos[i][j] - otra.datos[i][j];
            }
        }
        return resultado;
    }

    // Módulo 4: Mostrar el resultado (Método 'de instancia')
    public void mostrar(String operacion) {
        System.out.println("\n--- Resultado de " + operacion + " ---");
        
        // Usa 'this.filas' y 'this.columnas' para saber su propio tamaño
        for (int i = 0; i < this.filas; i++) {
            System.out.print("[");
            for (int j = 0; j < this.columnas; j++) {
                // Muestra sus propios datos ('this.datos')
                System.out.printf("%4d", this.datos[i][j]);
            }
            System.out.println(" ]");
        }
    }
}
