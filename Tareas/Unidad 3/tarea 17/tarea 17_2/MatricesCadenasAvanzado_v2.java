import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class MatricesCadenasAvanzado_v2 {

    static String[][] M = new String[20][20];
    static String[][] N = new String[20][20];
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
    // UTILIDADES BASICAS DE MATRICES
    // ============================================================

    public static void InicializarMatriz(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = "";
            }
        }
    }

    public static void LlenarManual(String[][] mat) throws IOException {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                String val = Leer("M[" + (i + 1) + "," + (j + 1) + "]");
                mat[i][j] = (val == null) ? "" : val;
            }
        }
    }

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
    // OPERACIONES BASICAS (6 - 20)
    // ============================================================

    public static void BuscarPalabra(String[][] mat) throws IOException {
        String buscada = Leer("Palabra");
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
            System.out.println("No encontrada.");
        }
    }

    public static void ContarOcurrencias(String[][] mat) throws IOException {
        String buscada = Leer("Palabra");
        if (buscada == null) {
            System.out.println("Ocurrencias: 0");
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
        System.out.println("Ocurrencias: " + cont);
    }

    public static void ReemplazarPalabra(String[][] mat) throws IOException {
        String vieja = Leer("Vieja");
        String nueva = Leer("Nueva");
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
        System.out.println("Reemplazos: " + cont);
    }

    public static void PalabraMasLargaCorta(String[][] mat) {
        int lenMax = 0;
        int lenMin = 999;
        String masLarga = "";
        String masCorta = "";
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    int len = mat[i][j].length();
                    if (len > lenMax) {
                        lenMax = len;
                        masLarga = mat[i][j];
                    }
                    if (len < lenMin) {
                        lenMin = len;
                        masCorta = mat[i][j];
                    }
                }
            }
        }
        System.out.println("Mas larga: '" + masLarga + "' (" + lenMax + ")");
        System.out.println("Mas corta: '" + masCorta + "' (" + (lenMin == 999 ? 0 : lenMin) + ")");
    }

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

    public static void TranspuestaCad(String[][] mat, String[][] trans) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                trans[i][j] = mat[j][i];
            }
        }
        MostrarMatrizCad(trans, "M^T");
    }

    public static void ConcatenarTodo(String[][] mat) {
        String cadenaFinal = "";
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    cadenaFinal = cadenaFinal + mat[i][j] + " ";
                }
            }
        }
        System.out.println(cadenaFinal);
        System.out.println("Longitud: " + cadenaFinal.length());
    }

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
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty() && esPalindromo(mat[i][j])) {
                    System.out.println("[" + (i + 1) + "," + (j + 1) + "] = " + mat[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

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
        MostrarMatrizCad(mat, "M filas ordenadas");
    }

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
        MostrarMatrizCad(mat, "M ordenada global");
    }

    public static void ContarVocalesConsonantes(String[][] mat) {
        int vocales = 0;
        int consonantes = 0;
        String vocalesStr = "aeiouAEIOU";
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                for (int k = 0; k < mat[i][j].length(); k++) {
                    char c = mat[i][j].charAt(k);
                    if (vocalesStr.indexOf(c) >= 0) {
                        vocales++;
                    } else if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                        consonantes++;
                    }
                }
            }
        }
        System.out.println("Vocales: " + vocales + " | Consonantes: " + consonantes);
    }

    public static void ConvertirMayusculas(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = mat[i][j].toUpperCase();
            }
        }
        MostrarMatrizCad(mat, "M mayusculas");
    }

    public static void ConvertirMinusculas(String[][] mat) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                mat[i][j] = mat[i][j].toLowerCase();
            }
        }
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
        MostrarMatrizCad(mat, "M invertida");
    }

    public static void FiltrarPorLongitud(String[][] mat) throws IOException {
        String txt = Leer("Longitud minima");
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
        System.out.println("Eliminadas: " + eliminadas);
        MostrarMatrizCad(mat, "M filtrada");
    }

    // ============================================================
    // 21. BUSQUEDA CON COMODINES (* y ?) - Tabla DP
    // ============================================================

    public static boolean coincideComodin(String texto, String patron) {
        int lt = texto.length();
        int lp = patron.length();
        boolean[][] dp = new boolean[lt + 1][lp + 1];
        dp[0][0] = true;

        for (int j = 1; j <= lp; j++) {
            if (patron.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            } else {
                dp[0][j] = false;
            }
        }
        for (int i = 1; i <= lt; i++) {
            dp[i][0] = false;
        }
        for (int i = 1; i <= lt; i++) {
            for (int j = 1; j <= lp; j++) {
                char cPatron = patron.charAt(j - 1);
                char cTexto = texto.charAt(i - 1);
                if (cPatron == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (cPatron == '?' || cPatron == cTexto) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }
        return dp[lt][lp];
    }

    public static void BusquedaComodines(String[][] mat) throws IOException {
        String patron = Leer("Patron (use * y ?)");
        if (patron == null) {
            return;
        }
        int cont = 0;
        System.out.println("Coincidencias:");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()
                        && coincideComodin(mat[i][j].toLowerCase(), patron.toLowerCase())) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + mat[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    // ============================================================
    // 22. BUSQUEDA CON REGEX SIMPLIFICADO (^ $ . * + ? \d \w)
    // ============================================================

    public static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean esLetraNum(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || esDigito(c);
    }

    public static boolean matchChar(char car, char pat) {
        if (pat == '.') {
            return true;
        } else if (pat == 'd') {
            return esDigito(car);
        } else if (pat == 'w') {
            return esLetraNum(car);
        }
        return car == pat;
    }

    public static boolean coincideRegex(String texto, String patron) {
        int lt = texto.length();
        int lp = patron.length();
        int i = 0;
        int j = 0;
        boolean ancladoFin = false;
        boolean ok = true;

        if (lp > 0 && patron.charAt(0) == '^') {
            j = 1;
        }
        if (lp > j && patron.charAt(lp - 1) == '$') {
            ancladoFin = true;
            lp--;
        }

        while (j < lp && ok) {
            char c = patron.charAt(j);
            if (c == '\\' && j + 1 < lp) {
                j++;
                c = patron.charAt(j);
            }
            char cSig = (j + 1 < lp) ? patron.charAt(j + 1) : '\0';
            boolean cuant = (cSig == '*' || cSig == '+' || cSig == '?');

            if (cuant) {
                if (cSig == '*') {
                    while (i < lt && matchChar(texto.charAt(i), c)) {
                        i++;
                    }
                } else if (cSig == '+') {
                    if (i >= lt || !matchChar(texto.charAt(i), c)) {
                        ok = false;
                    } else {
                        while (i < lt && matchChar(texto.charAt(i), c)) {
                            i++;
                        }
                    }
                } else {
                    if (i < lt && matchChar(texto.charAt(i), c)) {
                        i++;
                    }
                }
                j += 2;
            } else {
                if (i >= lt) {
                    ok = false;
                } else if (matchChar(texto.charAt(i), c)) {
                    i++;
                    j++;
                } else {
                    ok = false;
                }
            }
        }

        if (ok && ancladoFin && i < lt) {
            ok = false;
        }
        return ok;
    }

    public static void BusquedaRegexSimple(String[][] mat) throws IOException {
        String patron = Leer("Patron regex (^ $ . * + ? \\d \\w)");
        if (patron == null) {
            return;
        }
        int cont = 0;
        System.out.println("Coincidencias:");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty() && coincideRegex(mat[i][j], patron)) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + mat[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    // ============================================================
    // 23. CONTAR PALABRAS DISTINTAS
    // ============================================================

    public static void ContarPalabrasDistintas(String[][] mat) {
        String[] unicas = new String[400];
        int distintos = 0;
        int total = 0;

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    total++;
                    String palabra = mat[i][j];
                    boolean yaEsta = false;
                    for (int k = 0; k < distintos; k++) {
                        if (unicas[k].equals(palabra)) {
                            yaEsta = true;
                        }
                    }
                    if (!yaEsta) {
                        unicas[distintos++] = palabra;
                    }
                }
            }
        }
        System.out.println("Total celdas con texto: " + total);
        System.out.println("Palabras distintas: " + distintos);
        System.out.println("\nListado:");
        for (int k = 0; k < distintos; k++) {
            System.out.println("  " + (k + 1) + ". " + unicas[k]);
        }
    }

    // ============================================================
    // 24. HISTOGRAMA DE FRECUENCIAS
    // ============================================================

    public static void HistogramaFrecuencias(String[][] mat) {
        String[] unicas = new String[400];
        int[] frec = new int[400];
        int distintos = 0;

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (!mat[i][j].isEmpty()) {
                    String palabra = mat[i][j];
                    boolean yaEsta = false;
                    for (int k = 0; k < distintos; k++) {
                        if (unicas[k].equals(palabra)) {
                            frec[k]++;
                            yaEsta = true;
                        }
                    }
                    if (!yaEsta) {
                        unicas[distintos] = palabra;
                        frec[distintos] = 1;
                        distintos++;
                    }
                }
            }
        }

        for (int a = 0; a < distintos - 1; a++) {
            for (int b = 0; b < distintos - 1 - a; b++) {
                if (frec[b] < frec[b + 1]) {
                    String tempPal = unicas[b];
                    unicas[b] = unicas[b + 1];
                    unicas[b + 1] = tempPal;

                    int tempF = frec[b];
                    frec[b] = frec[b + 1];
                    frec[b + 1] = tempF;
                }
            }
        }

        int maxF = 0;
        for (int k = 0; k < distintos; k++) {
            if (frec[k] > maxF) {
                maxF = frec[k];
            }
        }

        System.out.println("\n===== HISTOGRAMA DE FRECUENCIAS =====");
        for (int k = 0; k < distintos; k++) {
            int tamBarra = (maxF > 0) ? (frec[k] * 40) / maxF : 0;
            String barra = "";
            for (int a = 0; a < tamBarra; a++) {
                barra = barra + "#";
            }
            System.out.println(unicas[k] + " (" + frec[k] + "): " + barra);
        }
        System.out.println("\nTotal distintos: " + distintos);
    }

    // ============================================================
    // 25. FRECUENCIA DE LETRAS
    // ============================================================

    public static void FrecuenciaLetras(String[][] mat) {
        char[] letras = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        int[] freq = new int[26];
        int[] ordenIdx = new int[26];
        for (int k = 0; k < 26; k++) {
            ordenIdx[k] = k;
        }

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                String pal = mat[i][j].toLowerCase();
                for (int k = 0; k < pal.length(); k++) {
                    char c = pal.charAt(k);
                    for (int idx = 0; idx < 26; idx++) {
                        if (c == letras[idx]) {
                            freq[idx]++;
                        }
                    }
                }
            }
        }

        for (int a = 0; a < 25; a++) {
            for (int b = 0; b < 25 - a; b++) {
                if (freq[ordenIdx[b]] < freq[ordenIdx[b + 1]]) {
                    int temp = ordenIdx[b];
                    ordenIdx[b] = ordenIdx[b + 1];
                    ordenIdx[b + 1] = temp;
                }
            }
        }

        int maxF = 0;
        for (int k = 0; k < 26; k++) {
            if (freq[k] > maxF) {
                maxF = freq[k];
            }
        }

        System.out.println("\n===== FRECUENCIA DE LETRAS =====");
        for (int k = 0; k < 26; k++) {
            int idx = ordenIdx[k];
            if (freq[idx] > 0) {
                int tamBarra = (maxF > 0) ? (freq[idx] * 40) / maxF : 0;
                String barra = "";
                for (int a = 0; a < tamBarra; a++) {
                    barra = barra + "*";
                }
                System.out.println(letras[idx] + " (" + freq[idx] + "): " + barra);
            }
        }
    }

    // ============================================================
    // 26 Y 27. COMPARACION Y MAPA DE DIFERENCIAS
    // ============================================================

    public static void CompararMatrices(String[][] m1, String[][] m2) {
        int iguales = 0;
        int diferentes = 0;
        int vaciasM = 0;
        int vaciasN = 0;
        boolean sonIguales = true;

        System.out.println("\n===== COMPARACION M vs N =====");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (m1[i][j].isEmpty()) {
                    vaciasM++;
                }
                if (m2[i][j].isEmpty()) {
                    vaciasN++;
                }
                if (m1[i][j].equals(m2[i][j])) {
                    if (!m1[i][j].isEmpty()) {
                        iguales++;
                    }
                } else {
                    diferentes++;
                    sonIguales = false;
                    System.out.println("  Dif [" + (i + 1) + "," + (j + 1) + "]: M='"
                            + m1[i][j] + "' vs N='" + m2[i][j] + "'");
                }
            }
        }
        System.out.println("\n----- RESULTADOS -----");
        System.out.println("Celdas iguales (no vacias): " + iguales);
        System.out.println("Celdas diferentes:          " + diferentes);
        System.out.println("Vacias en M:                " + vaciasM);
        System.out.println("Vacias en N:                " + vaciasN);
        System.out.println(sonIguales
                ? "\nRESULTADO: M y N son IDENTICAS."
                : "\nRESULTADO: M y N son DIFERENTES.");
    }

    public static void MapaDiferencias(String[][] m1, String[][] m2) {
        System.out.println("\n===== MAPA DE DIFERENCIAS ( . = igual | X = difiere ) =====");
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                System.out.print(m1[i][j].equals(m2[i][j]) ? " . " : " X ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    // MODELO DE SISTEMA DE MENU (CAPITULO 4)
    // ============================================================

    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "--- BASICAS ---",
            "1. Llenar M manualmente",
            "2. Llenar M con palabras aleatorias",
            "3. Llenar N con palabras aleatorias",
            "4. Mostrar M",
            "5. Mostrar N",
            "6. Buscar palabra exacta",
            "7. Contar ocurrencias",
            "8. Reemplazar palabra",
            "9. Mostrar mas larga / mas corta",
            "10. Contar vacias / llenas",
            "11. Transpuesta de M",
            "12. Concatenar toda M",
            "13. Buscar palindromos",
            "14. Ordenar filas de M",
            "15. Ordenar toda M",
            "16. Contar vocales y consonantes",
            "17. Convertir a MAYUSCULAS",
            "18. Convertir a minusculas",
            "19. Invertir palabras",
            "20. Filtrar por longitud minima",
            "--- AVANZADAS ---",
            "21. Busqueda con comodines (* y ?)",
            "22. Busqueda con patron regex simplificado",
            "23. Contar palabras distintas en M",
            "24. Histograma de frecuencias de palabras",
            "25. Frecuencia de letras en M",
            "26. Comparar M y N (igualdad y diferencias)",
            "27. Mapa visual de diferencias M vs N",
            "0. Salir"
        };

        String opcion = "-1";
        do {
            opcion = DesplegarMenu("===== MATRICES DE CADENAS AVANZADO v2 =====", opciones);
            if (opcion == null) {
                System.out.println("Opcion incorrecta.");
            } else {
                switch (opcion) {
                    case "1":  LlenarManual(M); break;
                    case "2":  LlenarAleatorio(M); break;
                    case "3":  LlenarAleatorio(N); break;
                    case "4":  MostrarMatrizCad(M, "M"); break;
                    case "5":  MostrarMatrizCad(N, "N"); break;
                    case "6":  BuscarPalabra(M); break;
                    case "7":  ContarOcurrencias(M); break;
                    case "8":  ReemplazarPalabra(M); break;
                    case "9":  PalabraMasLargaCorta(M); break;
                    case "10": ContarVacias(M); break;
                    case "11": TranspuestaCad(M, T); break;
                    case "12": ConcatenarTodo(M); break;
                    case "13": BuscarPalindromos(M); break;
                    case "14": OrdenarFilas(M); break;
                    case "15": OrdenarToda(M); break;
                    case "16": ContarVocalesConsonantes(M); break;
                    case "17": ConvertirMayusculas(M); break;
                    case "18": ConvertirMinusculas(M); break;
                    case "19": InvertirPalabras(M); break;
                    case "20": FiltrarPorLongitud(M); break;
                    case "21": BusquedaComodines(M); break;
                    case "22": BusquedaRegexSimple(M); break;
                    case "23": ContarPalabrasDistintas(M); break;
                    case "24": HistogramaFrecuencias(M); break;
                    case "25": FrecuenciaLetras(M); break;
                    case "26": CompararMatrices(M, N); break;
                    case "27": MapaDiferencias(M, N); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion."); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        InicializarMatriz(M);
        InicializarMatriz(N);
        MenuPrincipal();
    }
}
