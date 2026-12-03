import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class MatricesCadenas20x20 {

    static String[][] M = new String[20][20];
    static String[][] T = new String[20][20];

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
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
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

    public static String RellenarEspacios(String dato, int tamano) {
        String cadena = dato;
        for (int ciclo = dato.length(); ciclo < tamano; ciclo++) {
            cadena = cadena + " ";
        }
        return cadena;
    }

    // ============================================================
    // INICIALIZAR MATRIZ CON CADENAS VACIAS
    // ============================================================

    public static void InicializarMatriz(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = "";
            }
        }
    }

    // ============================================================
    // 1. LLENAR MANUALMENTE
    // ============================================================

    public static void LlenarManual(String[][] mat) throws IOException {
        System.out.println("Ingrese las palabras (Enter para dejar vacio):");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                String val = Leer("M[" + (i + 1) + "," + (j + 1) + "]");
                mat[i][j] = (val == null) ? "" : val;
            }
        }
        System.out.println("Matriz llenada.");
    }

    // ============================================================
    // 2. LLENAR CON PALABRAS ALEATORIAS
    // ============================================================

    public static void LlenarAleatorio(String[][] mat) {
        String[] palabras = {
            "sol", "luna", "mar", "cielo", "arbol",
            "reconocer", "oso", "radar", "computadora", "libro",
            "nube", "fuego", "anilina", "programa", "a"
        };
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                int idx = random.nextInt(palabras.length);
                mat[i][j] = palabras[idx];
            }
        }
        System.out.println("Matriz llenada con palabras aleatorias.");
    }

    // ============================================================
    // 3. MOSTRAR MATRIZ CON FORMATO FIJO (ancho 12)
    // ============================================================

    public static void MostrarMatrizCad(String[][] mat, String nombre) {
        System.out.println();
        System.out.println("===== MATRIZ " + nombre + " =====");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                System.out.print(RellenarEspacios(mat[i][j], 12));
            }
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    // 4. BUSCAR UNA PALABRA
    // ============================================================

    public static void BuscarPalabra(String[][] mat) throws IOException {
        String buscada = Leer("Palabra a buscar");
        if (buscada == null) {
            System.out.println("Dato nulo.");
            return;
        }
        boolean encontrada = false;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (mat[i][j].equals(buscada)) {
                    System.out.println("Encontrada en [" + (i + 1) + "," + (j + 1) + "]");
                    encontrada = true;
                }
            }
        }
        if (!encontrada) {
            System.out.println("Palabra no encontrada.");
        }
    }

    // ============================================================
    // 5. CONTAR OCURRENCIAS
    // ============================================================

    public static void ContarOcurrencias(String[][] mat) throws IOException {
        String buscada = Leer("Palabra a contar");
        if (buscada == null) {
            System.out.println("Dato nulo.");
            return;
        }
        int cont = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (mat[i][j].equals(buscada)) {
                    cont++;
                }
            }
        }
        System.out.println("Ocurrencias de '" + buscada + "': " + cont);
    }

    // ============================================================
    // 6. REEMPLAZAR PALABRA
    // ============================================================

    public static void ReemplazarPalabra(String[][] mat) throws IOException {
        String vieja = Leer("Palabra a reemplazar");
        String nueva = Leer("Nueva palabra");
        if (vieja == null) {
            System.out.println("Dato nulo.");
            return;
        }
        if (nueva == null) {
            nueva = "";
        }
        int cont = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (mat[i][j].equals(vieja)) {
                    mat[i][j] = nueva;
                    cont++;
                }
            }
        }
        System.out.println("Reemplazos realizados: " + cont);
    }

    // ============================================================
    // 7. PALABRA MAS LARGA Y MAS CORTA (no vacias)
    // ============================================================

    public static void PalabraMasLargaCorta(String[][] mat) {
        int lenMax = 0;
        int lenMin = 999;
        String masLarga = "";
        String masCorta = "";
        int posMaxF = 0, posMaxC = 0, posMinF = 0, posMinC = 0;

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    int len = mat[i][j].length();
                    if (len > lenMax) {
                        lenMax = len;
                        masLarga = mat[i][j];
                        posMaxF = i + 1;
                        posMaxC = j + 1;
                    }
                    if (len < lenMin) {
                        lenMin = len;
                        masCorta = mat[i][j];
                        posMinF = i + 1;
                        posMinC = j + 1;
                    }
                }
            }
        }
        System.out.println("Mas larga: '" + masLarga + "' (" + lenMax + " chars) en [" + posMaxF + "," + posMaxC + "]");
        System.out.println("Mas corta: '" + masCorta + "' (" + (lenMin == 999 ? 0 : lenMin) + " chars) en [" + posMinF + "," + posMinC + "]");
    }

    // ============================================================
    // 8. CONTAR CELDAS VACIAS
    // ============================================================

    public static void ContarVacias(String[][] mat) {
        int vacias = 0;
        int llenas = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (mat[i][j].isEmpty()) {
                    vacias++;
                } else {
                    llenas++;
                }
            }
        }
        System.out.println("Vacias: " + vacias + " | Llenas: " + llenas);
    }

    // ============================================================
    // 9. TRANSPUESTA
    // ============================================================

    public static void TranspuestaCad(String[][] mat, String[][] trans) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                trans[i][j] = mat[j][i];
            }
        }
        System.out.println("Transpuesta generada.");
        MostrarMatrizCad(trans, "M^T");
    }

    // ============================================================
    // 10. CONCATENAR TODA LA MATRIZ
    // ============================================================

    public static void ConcatenarTodo(String[][] mat) {
        String cadenaFinal = "";
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    cadenaFinal = cadenaFinal + mat[i][j] + " ";
                }
            }
        }
        System.out.println("Cadena concatenada:");
        System.out.println(cadenaFinal);
        System.out.println("Longitud total: " + cadenaFinal.length());
    }

    // ============================================================
    // 11. PALINDROMOS
    // ============================================================

    public static boolean esPalindromo(String palabra) {
        int len = palabra.length();
        if (len < 2) {
            return false;
        }
        for (int i = 0; i < len / 2; i++) {
            if (palabra.charAt(i) != palabra.charAt(len - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void BuscarPalindromos(String[][] mat) {
        int cont = 0;
        System.out.println("Palindromos encontrados:");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty() && esPalindromo(mat[i][j])) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + mat[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    // ============================================================
    // 12. ORDENAR CADA FILA ALFABETICAMENTE (burbuja)
    // ============================================================

    public static void OrdenarFilas(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 19; j++) {
                for (int k = 0; k < 19 - j; k++) {
                    if (mat[i][k].compareTo(mat[i][k + 1]) > 0) {
                        String temp = mat[i][k];
                        mat[i][k] = mat[i][k + 1];
                        mat[i][k + 1] = temp;
                    }
                }
            }
        }
        System.out.println("Filas ordenadas alfabeticamente.");
        MostrarMatrizCad(mat, "M ordenada por filas");
    }

    // ============================================================
    // 13. ORDENAR TODA LA MATRIZ (vector plano)
    // ============================================================

    public static void OrdenarToda(String[][] mat) {
        String[] V = new String[400];
        int idx = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                V[idx++] = mat[i][j];
            }
        }
        for (int a = 0; a < 399; a++) {
            for (int b = 0; b < 399 - a; b++) {
                if (V[b].compareTo(V[b + 1]) > 0) {
                    String temp = V[b];
                    V[b] = V[b + 1];
                    V[b + 1] = temp;
                }
            }
        }
        idx = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = V[idx++];
            }
        }
        System.out.println("Matriz ordenada globalmente.");
        MostrarMatrizCad(mat, "M ordenada global");
    }

    // ============================================================
    // 14. CONTAR VOCALES Y CONSONANTES
    // ============================================================

    public static void ContarVocalesConsonantes(String[][] mat) {
        int vocales = 0;
        int consonantes = 0;
        String vocalesStr = "aeiouAEIOU";

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                for (int k = 0; k < mat[i][j].length(); k++) {
                    char c = mat[i][j].charAt(k);
                    if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                        if (vocalesStr.indexOf(c) >= 0) {
                            vocales++;
                        } else {
                            consonantes++;
                        }
                    }
                }
            }
        }
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
    }

    // ============================================================
    // 15 - 18. TRANSFORMACIONES DE TEXTO Y FILTRADO
    // ============================================================

    public static void ConvertirMayusculas(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = mat[i][j].toUpperCase();
            }
        }
        System.out.println("Convertido a MAYUSCULAS.");
        MostrarMatrizCad(mat, "M mayusculas");
    }

    public static void ConvertirMinusculas(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = mat[i][j].toLowerCase();
            }
        }
        System.out.println("Convertido a minusculas.");
        MostrarMatrizCad(mat, "M minusculas");
    }

    public static void InvertirPalabras(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                String invertida = "";
                for (int k = mat[i][j].length() - 1; k >= 0; k--) {
                    invertida = invertida + mat[i][j].charAt(k);
                }
                mat[i][j] = invertida;
            }
        }
        System.out.println("Palabras invertidas.");
        MostrarMatrizCad(mat, "M invertida");
    }

    public static void FiltrarPorLongitud(String[][] mat) throws IOException {
        String txt = Leer("Longitud minima a conservar");
        if (!EvaluarNumerico(txt, 1)) {
            System.out.println("Longitud invalida.");
            return;
        }
        int minLen = Integer.parseInt(txt);
        int eliminadas = 0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty() && mat[i][j].length() < minLen) {
                    mat[i][j] = "";
                    eliminadas++;
                }
            }
        }
        System.out.println("Palabras eliminadas: " + eliminadas);
        MostrarMatrizCad(mat, "M filtrada");
    }

    // ============================================================
    // MODELO DE SISTEMA DE MENU (CAPITULO 4)
    // ============================================================

    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "1. Llenar matriz manualmente",
            "2. Llenar con palabras aleatorias",
            "3. Mostrar matriz",
            "4. Buscar una palabra (posicion)",
            "5. Contar ocurrencias de una palabra",
            "6. Reemplazar palabra por otra",
            "7. Mostrar la palabra mas larga y mas corta",
            "8. Contar cuantas celdas estan vacias",
            "9. Transpuesta de la matriz",
            "10. Concatenar toda la matriz en una cadena",
            "11. Buscar palindromos en la matriz",
            "12. Ordenar cada fila alfabeticamente",
            "13. Ordenar toda la matriz alfabeticamente",
            "14. Contar vocales y consonantes totales",
            "15. Convertir todo a MAYUSCULAS",
            "16. Convertir todo a minusculas",
            "17. Invertir cada palabra",
            "18. Filtrar palabras por longitud minima",
            "0. Salir"
        };

        String opcion = "-1";
        do {
            opcion = DesplegarMenu("===== MATRICES DE CADENAS 20x20 =====", opciones);
            if (opcion == null) {
                System.out.println("Opcion incorrecta.");
            } else {
                switch (opcion) {
                    case "1":  LlenarManual(M); break;
                    case "2":  LlenarAleatorio(M); break;
                    case "3":  MostrarMatrizCad(M, "M"); break;
                    case "4":  BuscarPalabra(M); break;
                    case "5":  ContarOcurrencias(M); break;
                    case "6":  ReemplazarPalabra(M); break;
                    case "7":  PalabraMasLargaCorta(M); break;
                    case "8":  ContarVacias(M); break;
                    case "9":  TranspuestaCad(M, T); break;
                    case "10": ConcatenarTodo(M); break;
                    case "11": BuscarPalindromos(M); break;
                    case "12": OrdenarFilas(M); break;
                    case "13": OrdenarToda(M); break;
                    case "14": ContarVocalesConsonantes(M); break;
                    case "15": ConvertirMayusculas(M); break;
                    case "16": ConvertirMinusculas(M); break;
                    case "17": InvertirPalabras(M); break;
                    case "18": FiltrarPorLongitud(M); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion."); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        InicializarMatriz(M);
        MenuPrincipal();
    }
}
