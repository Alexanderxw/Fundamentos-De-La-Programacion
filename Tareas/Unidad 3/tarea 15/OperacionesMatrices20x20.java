import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class OperacionesMatrices20x20 {

    static int[][] A = new int[20][20];
    static int[][] B = new int[20][20];
    static int[][] C = new int[20][20];

    static final BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
    static final Random random = new Random();

    // ============================================================
    // FUNCIONES DEL CAPITULO 3 (E/S, MENUS Y VALIDACION)
    // ============================================================

    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        int i = 0;
        while (i < opciones.length) {
            cadena = cadena + opciones[i] + "\n";
            i++;
        }
        return cadena;
    }

    public static String Dialogo(String texto) throws IOException {
        System.out.println(texto + " : ");
        String cadena = lectura.readLine();
        if (cadena == null) {
            System.out.println("Fin de la entrada. Saliendo del sistema.");
            System.exit(0);
        }
        return cadena;
    }

    public static String Leer(String texto) throws IOException {
        String cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) {
                cadena = null;
            }
        }
        return cadena;
    }

    public static String DesplegarMenu(String titulo, String[] menu) throws IOException {
        String cadena = titulo + "\n\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\nQue opcion deseas";
        return Leer(cadena);
    }

    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        int inicio = (dato.charAt(0) == '-' && dato.length() > 1) ? 1 : 0;
        for (int i = inicio; i < dato.length(); i++) {
            if (!Character.isDigit(dato.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean EvaluarNumerico(String dato, int tipo) {
        if (tipo == 1) {
            return EsNumeroEntero(dato);
        }
        return false;
    }

    public static int LeerEntero(String mensaje) throws IOException {
        while (true) {
            String dato = Leer(mensaje);
            if (dato != null && EvaluarNumerico(dato, 1)) {
                return Integer.parseInt(dato);
            }
            System.out.println("Valor no valido. Ingrese un numero entero.");
        }
    }

    // ============================================================
    // UTILIDADES BASICAS DE MATRICES
    // ============================================================

    public static void LlenarManual(int[][] m, String nombre) throws IOException {
        System.out.println("Llenando matriz " + nombre + " (20x20):");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                m[i][j] = LeerEntero("Ingrese " + nombre + "[" + (i + 1) + "," + (j + 1) + "]");
            }
        }
        System.out.println("Matriz " + nombre + " llenada correctamente.");
    }

    public static void LlenarAleatorio(int[][] m, String nombre) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                m[i][j] = random.nextInt(9) + 1;
            }
        }
        System.out.println("Matriz " + nombre + " llenada con valores aleatorios.");
    }

    public static void MostrarMatriz(int[][] m, String nombre) {
        System.out.println();
        System.out.println("===== MATRIZ " + nombre + " =====");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    // OPERACIONES (6 - 17)
    // ============================================================

    public static void SumaMatrices(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Suma A + B realizada.");
        MostrarMatriz(c, "C = A + B");
    }

    public static void RestaMatrices(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }
        System.out.println("Resta A - B realizada.");
        MostrarMatriz(c, "C = A - B");
    }

    public static void MultiplicacionMatrices(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = 0;
                for (int k = 0; k < 20; k++) {
                    c[i][j] = c[i][j] + a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("Multiplicacion A x B realizada.");
        MostrarMatriz(c, "C = A x B");
    }

    public static void Transpuesta(int[][] a, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = a[j][i];
            }
        }
        System.out.println("Transpuesta de A realizada.");
        MostrarMatriz(c, "C = A^T");
    }

    public static void Escalar(int[][] a, int[][] c) throws IOException {
        int k = LeerEntero("Ingrese el escalar k");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = a[i][j] * k;
            }
        }
        System.out.println("Multiplicacion por escalar realizada.");
        MostrarMatriz(c, "C = A x k");
    }

    public static void Identidad(int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = (i == j) ? 1 : 0;
            }
        }
        System.out.println("Matriz identidad generada.");
        MostrarMatriz(c, "I (identidad)");
    }

    public static void Traza(int[][] a) {
        int suma = 0;
        for (int i = 0; i < 20; i++) {
            suma += a[i][i];
        }
        System.out.println("La traza de A es: " + suma);
    }

    public static void EsSimetrica(int[][] a) {
        boolean esSim = true;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (a[i][j] != a[j][i]) {
                    esSim = false;
                }
            }
        }
        if (esSim) {
            System.out.println("La matriz A ES SIMETRICA (A = A^T).");
        } else {
            System.out.println("La matriz A NO es simetrica.");
        }
    }

    public static void SumaElementos(int[][] a) {
        int suma = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                suma += a[i][j];
            }
        }
        System.out.println("La suma de todos los elementos de A es: " + suma);
    }

    public static void MayorMenor(int[][] a) {
        int mayor = a[0][0];
        int menor = a[0][0];
        int posMayF = 1, posMayC = 1, posMenF = 1, posMenC = 1;

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (a[i][j] > mayor) {
                    mayor = a[i][j];
                    posMayF = i + 1;
                    posMayC = j + 1;
                }
                if (a[i][j] < menor) {
                    menor = a[i][j];
                    posMenF = i + 1;
                    posMenC = j + 1;
                }
            }
        }
        System.out.println("Mayor elemento: " + mayor + " en posicion [" + posMayF + "," + posMayC + "]");
        System.out.println("Menor elemento: " + menor + " en posicion [" + posMenF + "," + posMenC + "]");
    }

    public static void Hadamard(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = a[i][j] * b[i][j];
            }
        }
        System.out.println("Producto Hadamard (elemento a elemento) realizado.");
        MostrarMatriz(c, "C = A .* B");
    }

    public static void Potencia(int[][] a, int[][] c) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                c[i][j] = 0;
                for (int k = 0; k < 20; k++) {
                    c[i][j] = c[i][j] + a[i][k] * a[k][j];
                }
            }
        }
        System.out.println("Potencia A^2 realizada.");
        MostrarMatriz(c, "C = A^2");
    }

    // ============================================================
    // MODELO DE SISTEMA DE MENU (CAPITULO 4)
    // ============================================================

    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "1. Llenar matriz A manualmente",
            "2. Llenar matriz B manualmente",
            "3. Llenar A y B con numeros aleatorios (1-9)",
            "4. Mostrar matriz A",
            "5. Mostrar matriz B",
            "6. Suma A + B",
            "7. Resta A - B",
            "8. Multiplicacion A x B",
            "9. Transpuesta de A",
            "10. Multiplicacion por escalar (A x k)",
            "11. Matriz identidad 20x20",
            "12. Traza de A (suma diagonal)",
            "13. Determinar si A es simetrica",
            "14. Suma de todos los elementos de A",
            "15. Elemento mayor y menor de A",
            "16. Producto de matrices elemento a elemento (Hadamard)",
            "17. Potencia A^2 (A x A)",
            "0. Salir"
        };

        String opcion = "-1";
        do {
            opcion = DesplegarMenu("===== OPERACIONES CON MATRICES 20x20 =====", opciones);
            if (opcion == null) {
                System.out.println("Opcion incorrecta.");
            } else {
                switch (opcion) {
                    case "1":  LlenarManual(A, "A"); break;
                    case "2":  LlenarManual(B, "B"); break;
                    case "3":
                        LlenarAleatorio(A, "A");
                        LlenarAleatorio(B, "B");
                        break;
                    case "4":  MostrarMatriz(A, "A"); break;
                    case "5":  MostrarMatriz(B, "B"); break;
                    case "6":  SumaMatrices(A, B, C); break;
                    case "7":  RestaMatrices(A, B, C); break;
                    case "8":  MultiplicacionMatrices(A, B, C); break;
                    case "9":  Transpuesta(A, C); break;
                    case "10": Escalar(A, C); break;
                    case "11": Identidad(C); break;
                    case "12": Traza(A); break;
                    case "13": EsSimetrica(A); break;
                    case "14": SumaElementos(A); break;
                    case "15": MayorMenor(A); break;
                    case "16": Hadamard(A, B, C); break;
                    case "17": Potencia(A, C); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion."); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        MenuPrincipal();
    }
}
