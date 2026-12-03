import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Random;

public class OperacionesAvanzadasV3 {

    static double[][] A = new double[50][50];
    static double[][] L = new double[50][50];
    static double[][] U = new double[50][50];
    static double[][] Q = new double[50][50];
    static double[][] R = new double[50][50];
    static double[][] V = new double[50][50];
    static double[] S = new double[50];
    static double[][] inv = new double[50][50];
    static double[] b = new double[50];
    static double[] x = new double[50];
    static double[] x0 = new double[50];
    static double[] eigvals = new double[50];
    static int n = 20;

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

    public static boolean EsNumeroDouble(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        boolean punto = false;
        boolean hayDigito = false;
        int inicio = (dato.charAt(0) == '-' && dato.length() > 1) ? 1 : 0;
        for (int i = inicio; i < dato.length(); i++) {
            char c = dato.charAt(i);
            if (Character.isDigit(c)) {
                hayDigito = true;
            } else if (c == '.' && !punto) {
                punto = true;
            } else {
                return false;
            }
        }
        return hayDigito;
    }

    public static boolean EvaluarNumerico(String dato, int tipo) {
        if (tipo == 1) return EsNumeroEntero(dato);
        if (tipo == 2) return EsNumeroDouble(dato);
        return false;
    }

    public static int LeerEntero(String mensaje) throws IOException {
        while (true) {
            String dato = Leer(mensaje);
            if (dato != null && EvaluarNumerico(dato, 1)) {
                return Integer.parseInt(dato);
            }
            System.out.println("Valor entero invalido.");
        }
    }

    public static double LeerReal(String mensaje) throws IOException {
        while (true) {
            String dato = Leer(mensaje);
            if (dato != null && (EvaluarNumerico(dato, 2) || EvaluarNumerico(dato, 1))) {
                return Double.parseDouble(dato);
            }
            System.out.println("Valor numerico invalido.");
        }
    }

    // ============================================================
    // UTILIDADES BASICAS
    // ============================================================

    public static void CambiarTamanio() throws IOException {
        int nuevo = LeerEntero("Nuevo tamanio (1-50)");
        if (nuevo < 1 || nuevo > 50) {
            nuevo = 20;
        }
        n = nuevo;
        System.out.println("Tamanio = " + n);
    }

    public static void LlenarAleatorio(double[][] m, int tam) {
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = random.nextInt(9) + 1;
            }
        }
        System.out.println("Matriz aleatoria generada.");
    }

    public static void LlenarManual(double[][] m, int tam) throws IOException {
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = LeerReal("A[" + (i + 1) + "," + (j + 1) + "]");
            }
        }
    }

    public static void MostrarMatriz(double[][] m, int tam, String nombre) {
        System.out.println("\n===== " + nombre + " (" + tam + "x" + tam + ") =====");
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                System.out.printf(Locale.US, "%8.3f ", m[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    // OPERACIONES BASICAS (5 - 8)
    // ============================================================

    public static void DeterminanteGauss(double[][] a, int tam) {
        double[][] m = new double[50][50];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = a[i][j];
            }
        }
        double signo = 1.0;
        boolean singular = false;

        for (int k = 0; k < tam - 1; k++) {
            int pivoteFila = k;
            for (int i = k + 1; i < tam; i++) {
                if (Math.abs(m[i][k]) > Math.abs(m[pivoteFila][k])) {
                    pivoteFila = i;
                }
            }
            if (Math.abs(m[pivoteFila][k]) < 0.000001) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                for (int j = 0; j < tam; j++) {
                    double temp = m[k][j];
                    m[k][j] = m[pivoteFila][j];
                    m[pivoteFila][j] = temp;
                }
                signo *= -1.0;
            }
            for (int i = k + 1; i < tam; i++) {
                double factor = m[i][k] / m[k][k];
                for (int j = k; j < tam; j++) {
                    m[i][j] -= factor * m[k][j];
                }
            }
        }

        if (singular || Math.abs(m[tam - 1][tam - 1]) < 0.000001) {
            System.out.println("det(A) = 0");
        } else {
            double det = 1.0;
            for (int i = 0; i < tam; i++) {
                det *= m[i][i];
            }
            System.out.println("det(A) = " + (det * signo));
        }
    }

    public static void InversaGaussJordan(double[][] a, int tam, double[][] inversa) {
        double[][] m = new double[50][100];
        boolean singular = false;

        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = a[i][j];
                m[i][tam + j] = (i == j) ? 1.0 : 0.0;
            }
        }

        for (int k = 0; k < tam; k++) {
            int pivoteFila = k;
            for (int i = k + 1; i < tam; i++) {
                if (Math.abs(m[i][k]) > Math.abs(m[pivoteFila][k])) {
                    pivoteFila = i;
                }
            }
            if (Math.abs(m[pivoteFila][k]) < 0.000001) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                for (int j = 0; j < 2 * tam; j++) {
                    double temp = m[k][j];
                    m[k][j] = m[pivoteFila][j];
                    m[pivoteFila][j] = temp;
                }
            }
            double pivote = m[k][k];
            for (int j = 0; j < 2 * tam; j++) {
                m[k][j] /= pivote;
            }
            for (int i = 0; i < tam; i++) {
                if (i != k) {
                    double factor = m[i][k];
                    for (int j = 0; j < 2 * tam; j++) {
                        m[i][j] -= factor * m[k][j];
                    }
                }
            }
        }

        if (singular) {
            System.out.println("Matriz singular, sin inversa.");
        } else {
            for (int i = 0; i < tam; i++) {
                for (int j = 0; j < tam; j++) {
                    inversa[i][j] = m[i][tam + j];
                }
            }
            MostrarMatriz(inversa, tam, "A^-1");
        }
    }

    public static void RangoMatriz(double[][] a, int tam) {
        double[][] m = new double[50][50];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = a[i][j];
            }
        }
        int fila = 0;
        int rango = 0;
        for (int colPivote = 0; colPivote < tam && fila < tam; colPivote++) {
            int k = fila;
            while (k < tam && Math.abs(m[k][colPivote]) < 0.000001) {
                k++;
            }
            if (k < tam) {
                if (k != fila) {
                    for (int j = 0; j < tam; j++) {
                        double temp = m[fila][j];
                        m[fila][j] = m[k][j];
                        m[k][j] = temp;
                    }
                }
                for (int i = fila + 1; i < tam; i++) {
                    double factor = m[i][colPivote] / m[fila][colPivote];
                    for (int j = colPivote; j < tam; j++) {
                        m[i][j] -= factor * m[fila][j];
                    }
                }
                rango++;
                fila++;
            }
        }
        System.out.println("Rango = " + rango);
    }

    public static void ResolverSistema(double[][] a, int tam, double[] vecB, double[] vecX) throws IOException {
        double[][] m = new double[50][51];
        System.out.println("Ingrese vector b:");
        for (int i = 0; i < tam; i++) {
            vecB[i] = LeerReal("b[" + (i + 1) + "]");
        }
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = a[i][j];
            }
            m[i][tam] = vecB[i];
        }

        boolean singular = false;
        for (int k = 0; k < tam; k++) {
            int pivoteFila = k;
            for (int i = k + 1; i < tam; i++) {
                if (Math.abs(m[i][k]) > Math.abs(m[pivoteFila][k])) {
                    pivoteFila = i;
                }
            }
            if (Math.abs(m[pivoteFila][k]) < 0.000001) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                for (int j = 0; j <= tam; j++) {
                    double temp = m[k][j];
                    m[k][j] = m[pivoteFila][j];
                    m[pivoteFila][j] = temp;
                }
            }
            double pivote = m[k][k];
            for (int j = 0; j <= tam; j++) {
                m[k][j] /= pivote;
            }
            for (int i = 0; i < tam; i++) {
                if (i != k) {
                    double factor = m[i][k];
                    for (int j = 0; j <= tam; j++) {
                        m[i][j] -= factor * m[k][j];
                    }
                }
            }
        }

        if (singular) {
            System.out.println("Sin solucion unica.");
        } else {
            for (int i = 0; i < tam; i++) {
                vecX[i] = m[i][tam];
                System.out.println("x[" + (i + 1) + "] = " + vecX[i]);
            }
        }
    }

    // ============================================================
    // FACTORIZACIONES (9 - 13)
    // ============================================================

    public static void FactorizacionLU(double[][] a, int tam, double[][] matL, double[][] matU) {
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                matL[i][j] = 0;
                matU[i][j] = 0;
            }
        }
        for (int i = 0; i < tam; i++) {
            for (int j = i; j < tam; j++) {
                double suma = 0;
                for (int k = 0; k < i; k++) {
                    suma += matL[i][k] * matU[k][j];
                }
                matU[i][j] = a[i][j] - suma;
            }
            matL[i][i] = 1.0;
            if (Math.abs(matU[i][i]) < 0.000001) {
                System.out.println("Pivote ~0 en U[" + (i + 1) + "," + (i + 1) + "].");
            } else {
                for (int j = i + 1; j < tam; j++) {
                    double suma = 0;
                    for (int k = 0; k < i; k++) {
                        suma += matL[j][k] * matU[k][i];
                    }
                    matL[j][i] = (a[j][i] - suma) / matU[i][i];
                }
            }
        }
        System.out.println("LU completada.");
        MostrarMatriz(matL, tam, "L");
        MostrarMatriz(matU, tam, "U");
    }

    public static void ResolverLU(double[][] a, int tam, double[][] matL, double[][] matU,
            double[] vecB, double[] vecX) throws IOException {
        double[] y = new double[50];
        System.out.println("Ingrese b:");
        for (int i = 0; i < tam; i++) {
            vecB[i] = LeerReal("b[" + (i + 1) + "]");
        }
        if (matL[0][0] == 0) {
            FactorizacionLU(a, tam, matL, matU);
        }
        for (int i = 0; i < tam; i++) {
            double suma = 0;
            for (int j = 0; j < i; j++) {
                suma += matL[i][j] * y[j];
            }
            y[i] = vecB[i] - suma;
        }
        for (int i = tam - 1; i >= 0; i--) {
            double suma = 0;
            for (int j = i + 1; j < tam; j++) {
                suma += matU[i][j] * vecX[j];
            }
            if (Math.abs(matU[i][i]) < 0.000001) {
                System.out.println("Sistema singular.");
                return;
            }
            vecX[i] = (y[i] - suma) / matU[i][i];
        }
        for (int i = 0; i < tam; i++) {
            System.out.println("x[" + (i + 1) + "] = " + vecX[i]);
        }
    }

    public static void Cholesky(double[][] a, int tam, double[][] matL) {
        boolean positiva = true;
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                matL[i][j] = 0;
            }
        }
        for (int i = 0; i < tam && positiva; i++) {
            for (int j = 0; j <= i && positiva; j++) {
                double suma = 0;
                for (int k = 0; k < j; k++) {
                    suma += matL[i][k] * matL[j][k];
                }
                if (i == j) {
                    if (a[i][i] - suma <= 0) {
                        System.out.println("A no es definida positiva (falla en [" + (i + 1) + "]).");
                        positiva = false;
                    } else {
                        matL[i][j] = Math.sqrt(a[i][i] - suma);
                    }
                } else {
                    matL[i][j] = (Math.abs(matL[j][j]) < 0.000001) ? 0 : (a[i][j] - suma) / matL[j][j];
                }
            }
        }
        if (positiva) {
            System.out.println("Cholesky completada (A = L * L^T).");
            MostrarMatriz(matL, tam, "L");
        }
    }

    public static void ResolverCholesky(double[][] a, int tam, double[][] matL,
            double[] vecB, double[] vecX) throws IOException {
        double[] y = new double[50];
        System.out.println("Ingrese b:");
        for (int i = 0; i < tam; i++) {
            vecB[i] = LeerReal("b[" + (i + 1) + "]");
        }
        if (matL[0][0] == 0) {
            Cholesky(a, tam, matL);
        }
        for (int i = 0; i < tam; i++) {
            double suma = 0;
            for (int j = 0; j < i; j++) suma += matL[i][j] * y[j];
            if (Math.abs(matL[i][i]) < 0.000001) {
                System.out.println("L[" + (i + 1) + "," + (i + 1) + "] = 0");
                return;
            }
            y[i] = (vecB[i] - suma) / matL[i][i];
        }
        for (int i = tam - 1; i >= 0; i--) {
            double suma = 0;
            for (int j = i + 1; j < tam; j++) suma += matL[j][i] * vecX[j];
            if (Math.abs(matL[i][i]) < 0.000001) {
                System.out.println("L[" + (i + 1) + "," + (i + 1) + "] = 0");
                return;
            }
            vecX[i] = (y[i] - suma) / matL[i][i];
        }
        for (int i = 0; i < tam; i++) {
            System.out.println("x[" + (i + 1) + "] = " + vecX[i]);
        }
    }

    public static void FactorizacionQR(double[][] a, int tam, double[][] matQ, double[][] matR) {
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                matR[i][j] = 0;
                matQ[i][j] = a[i][j];
            }
        }
        for (int j = 0; j < tam; j++) {
            double suma = 0;
            for (int i = 0; i < tam; i++) suma += matQ[i][j] * matQ[i][j];
            matR[j][j] = Math.sqrt(suma);
            if (matR[j][j] < 0.000001) {
                System.out.println("Columna " + (j + 1) + " dependiente. QR puede ser inestable.");
            } else {
                for (int i = 0; i < tam; i++) matQ[i][j] /= matR[j][j];
                for (int k = j + 1; k < tam; k++) {
                    double dot = 0;
                    for (int i = 0; i < tam; i++) dot += matQ[i][j] * matQ[i][k];
                    matR[j][k] = dot;
                    for (int i = 0; i < tam; i++) matQ[i][k] -= dot * matQ[i][j];
                }
            }
        }
        System.out.println("QR completada.");
        MostrarMatriz(matQ, tam, "Q");
        MostrarMatriz(matR, tam, "R");
    }

    // ============================================================
    // METODOS ITERATIVOS (14 - 15)
    // ============================================================

    public static void Jacobi(double[][] a, int tam, double[] vecB, double[] vecX, double[] vecX0)
            throws IOException {
        double[] xNuevo = new double[50];
        System.out.println("Ingrese b:");
        for (int i = 0; i < tam; i++) vecB[i] = LeerReal("b[" + (i + 1) + "]");
        double tol = LeerReal("Tolerancia (ej 0.0001)");
        int maxIter = LeerEntero("Max iteraciones");

        for (int i = 0; i < tam; i++) {
            vecX[i] = 0;
            vecX0[i] = 0;
        }
        int iter = 0;
        boolean convergio = false;
        double error = 0;

        while (iter < maxIter && !convergio) {
            for (int i = 0; i < tam; i++) {
                double suma = 0;
                for (int j = 0; j < tam; j++) {
                    if (j != i) suma += a[i][j] * vecX0[j];
                }
                xNuevo[i] = (Math.abs(a[i][i]) < 0.000001) ? 0 : (vecB[i] - suma) / a[i][i];
            }
            error = 0;
            for (int i = 0; i < tam; i++) {
                error = Math.max(error, Math.abs(xNuevo[i] - vecX0[i]));
                vecX0[i] = xNuevo[i];
                vecX[i] = xNuevo[i];
            }
            iter++;
            if (error < tol) convergio = true;
        }
        if (convergio) {
            System.out.println("Convergencia en " + iter + " iters (err=" + error + ")");
            for (int i = 0; i < tam; i++) System.out.println("x[" + (i + 1) + "] = " + vecX[i]);
        } else {
            System.out.println("NO convergio en " + maxIter + " iters.");
        }
    }

    public static void GaussSeidel(double[][] a, int tam, double[] vecB, double[] vecX) throws IOException {
        System.out.println("Ingrese b:");
        for (int i = 0; i < tam; i++) vecB[i] = LeerReal("b[" + (i + 1) + "]");
        double tol = LeerReal("Tolerancia");
        int maxIter = LeerEntero("Max iteraciones");
        for (int i = 0; i < tam; i++) vecX[i] = 0;

        int iter = 0;
        boolean convergio = false;
        double error = 0;
        while (iter < maxIter && !convergio) {
            error = 0;
            for (int i = 0; i < tam; i++) {
                double suma = 0;
                for (int j = 0; j < tam; j++) {
                    if (j != i) suma += a[i][j] * vecX[j];
                }
                if (Math.abs(a[i][i]) < 0.000001) {
                    System.out.println("Diagonal cero en [" + (i + 1) + "].");
                } else {
                    double anterior = vecX[i];
                    vecX[i] = (vecB[i] - suma) / a[i][i];
                    error = Math.max(error, Math.abs(vecX[i] - anterior));
                }
            }
            iter++;
            if (error < tol) convergio = true;
        }
        if (convergio) {
            System.out.println("Convergencia en " + iter + " iters (err=" + error + ")");
            for (int i = 0; i < tam; i++) System.out.println("x[" + (i + 1) + "] = " + vecX[i]);
        } else {
            System.out.println("NO convergio en " + maxIter + " iters.");
        }
    }

    // ============================================================
    // VALORES PROPIOS Y SVD (16 - 18)
    // ============================================================

    public static void PotenciaIterada(double[][] a, int tam, double[] vecX0) throws IOException {
        double[] y = new double[50];
        double tol = LeerReal("Tolerancia");
        int maxIter = LeerEntero("Max iteraciones");
        for (int i = 0; i < tam; i++) vecX0[i] = 1.0;

        int iter = 0;
        double lambda = 0, lambdaAnt = 0;
        boolean convergio = false;

        while (iter < maxIter && !convergio) {
            for (int i = 0; i < tam; i++) {
                double suma = 0;
                for (int j = 0; j < tam; j++) suma += a[i][j] * vecX0[j];
                y[i] = suma;
            }
            double norma = 0;
            for (int i = 0; i < tam; i++) {
                if (Math.abs(y[i]) > norma) norma = Math.abs(y[i]);
            }
            if (norma < 0.000001) {
                System.out.println("Norma ~0, vector trivial.");
                break;
            }
            for (int i = 0; i < tam; i++) {
                if (Math.abs(y[i]) == norma) {
                    lambda = y[i] / vecX0[i];
                    break;
                }
            }
            for (int i = 0; i < tam; i++) vecX0[i] = y[i] / norma;
            double error = Math.abs(lambda - lambdaAnt);
            lambdaAnt = lambda;
            iter++;
            if (error < tol && iter > 1) convergio = true;
        }

        if (convergio) {
            System.out.println("Convergencia en " + iter + " iters.");
            System.out.println("Valor propio dominante: " + lambda);
            System.out.println("Vector propio:");
            for (int i = 0; i < tam; i++) System.out.println("v[" + (i + 1) + "] = " + vecX0[i]);
        } else {
            System.out.println("NO convergio. Ultimo lambda: " + lambda);
        }
    }

    public static void JacobiEigen(double[][] a, int tam, double[] vals, double[][] matV)
            throws IOException {
        double[][] m = new double[50][50];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                m[i][j] = a[i][j];
                matV[i][j] = (i == j) ? 1.0 : 0.0;
            }
        }
        double tol = LeerReal("Tolerancia (ej 0.0001)");
        int maxIter = 100 * tam * tam;
        int iter = 0;
        double off;

        do {
            off = 0;
            int p = 0, q = 1;
            for (int i = 0; i < tam; i++) {
                for (int j = i + 1; j < tam; j++) {
                    if (Math.abs(m[i][j]) > off) {
                        off = Math.abs(m[i][j]);
                        p = i;
                        q = j;
                    }
                }
            }
            if (off > tol) {
                double app = m[p][p], aqq = m[q][q], apq = m[p][q];
                double theta = (aqq - app) / (2.0 * apq);
                double t = (theta >= 0)
                        ? 1.0 / (theta + Math.sqrt(1.0 + theta * theta))
                        : -1.0 / (-theta + Math.sqrt(1.0 + theta * theta));
                double c = 1.0 / Math.sqrt(1.0 + t * t);
                double s = t * c;

                for (int k = 0; k < tam; k++) {
                    if (k != p && k != q) {
                        double temp = m[k][p];
                        m[k][p] = c * temp - s * m[k][q];
                        m[k][q] = s * temp + c * m[k][q];
                        m[p][k] = m[k][p];
                        m[q][k] = m[k][q];
                    }
                }
                m[p][p] = c * c * app - 2.0 * s * c * apq + s * s * aqq;
                m[q][q] = s * s * app + 2.0 * s * c * apq + c * c * aqq;
                m[p][q] = 0;
                m[q][p] = 0;

                for (int k = 0; k < tam; k++) {
                    double temp = matV[k][p];
                    matV[k][p] = c * temp - s * matV[k][q];
                    matV[k][q] = s * temp + c * matV[k][q];
                }
                iter++;
            }
        } while (off > tol && iter < maxIter);

        System.out.println("Iteraciones: " + iter);
        System.out.println("Valores propios (diagonal de M):");
        for (int i = 0; i < tam; i++) {
            vals[i] = m[i][i];
            System.out.println("lambda[" + (i + 1) + "] = " + vals[i]);
        }
        System.out.println("\nVectores propios (columnas de V):");
        MostrarMatriz(matV, tam, "V (columnas = vectores propios)");
    }

    public static void SVDSimplificado(double[][] a, int tam, double[] vecS) throws IOException {
        double[][] at = new double[50][50];
        double[][] ata = new double[50][50];
        double[][] matV = new double[50][50];
        double[] vals = new double[50];

        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                at[i][j] = a[j][i];
            }
        }
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                double suma = 0;
                for (int k = 0; k < tam; k++) suma += at[i][k] * a[k][j];
                ata[i][j] = suma;
            }
        }

        System.out.println("Calculando valores propios de A^T A...");
        JacobiEigen(ata, tam, vals, matV);

        for (int i = 0; i < tam; i++) {
            vecS[i] = Math.sqrt(Math.abs(vals[i]));
        }
        for (int i = 0; i < tam - 1; i++) {
            for (int j = i + 1; j < tam; j++) {
                if (vecS[j] > vecS[i]) {
                    double temp = vecS[i];
                    vecS[i] = vecS[j];
                    vecS[j] = temp;
                }
            }
        }
        System.out.println("\nValores singulares (sqrt de eigvals, orden descendente):");
        for (int i = 0; i < tam; i++) {
            System.out.println("sigma[" + (i + 1) + "] = " + vecS[i]);
        }
    }

    // ============================================================
    // ARCHIVOS (19 - 20)
    // ============================================================

    public static void GuardarMatriz(double[][] a, int tam) throws IOException {
        String ruta = Leer("Nombre del archivo para guardar (ej matriz.txt)");
        if (ruta == null) return;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write(String.valueOf(tam));
            bw.newLine();
            for (int i = 0; i < tam; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < tam; j++) {
                    if (j > 0) sb.append(" ");
                    sb.append(a[i][j]);
                }
                bw.write(sb.toString());
                bw.newLine();
            }
            System.out.println("Matriz guardada en " + ruta);
        }
    }

    public static void CargarMatriz(double[][] a) throws IOException {
        String ruta = Leer("Nombre del archivo para cargar");
        if (ruta == null) return;
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            int tamArchivo = Integer.parseInt(br.readLine().trim());
            if (tamArchivo >= 1 && tamArchivo <= 50) {
                n = tamArchivo;
            }
            for (int i = 0; i < n; i++) {
                String[] partes = br.readLine().trim().split("\\s+");
                for (int j = 0; j < n && j < partes.length; j++) {
                    a[i][j] = Double.parseDouble(partes[j]);
                }
            }
            System.out.println("Matriz cargada (" + n + "x" + n + ").");
        }
    }

    // ============================================================
    // MODELO DE SISTEMA DE MENU (CAPITULO 4)
    // ============================================================

    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "--- BASICAS ---",
            "1. Cambiar tamanio n",
            "2. Llenar A con aleatorios",
            "3. Llenar A manualmente",
            "4. Mostrar A",
            "5. Determinante por Gauss",
            "6. Inversa por Gauss-Jordan",
            "7. Rango",
            "8. Resolver Ax=b por Gauss-Jordan",
            "--- FACTORIZACIONES ---",
            "9. Factorizacion LU",
            "10. Resolver Ax=b via LU",
            "11. Descomposicion de Cholesky",
            "12. Resolver Ax=b via Cholesky",
            "13. Factorizacion QR (Gram-Schmidt)",
            "--- ITERATIVOS ---",
            "14. Metodo de Jacobi",
            "15. Metodo de Gauss-Seidel",
            "--- VALORES PROPIOS ---",
            "16. Valor propio dominante (potencias)",
            "17. Todos los valores propios (Jacobi simetricas)",
            "--- SVD ---",
            "18. SVD simplificado (valores singulares)",
            "--- ARCHIVOS ---",
            "19. Guardar matriz A en archivo",
            "20. Cargar matriz A desde archivo",
            "0. Salir"
        };

        String opcion = "-1";
        do {
            opcion = DesplegarMenu("===== OPERACIONES AVANZADAS v3 (Tamanio actual: "
                    + n + "x" + n + ") =====", opciones);
            if (opcion == null) {
                System.out.println("Opcion incorrecta.");
            } else {
                switch (opcion) {
                    case "1":  CambiarTamanio(); break;
                    case "2":  LlenarAleatorio(A, n); break;
                    case "3":  LlenarManual(A, n); break;
                    case "4":  MostrarMatriz(A, n, "A"); break;
                    case "5":  DeterminanteGauss(A, n); break;
                    case "6":  InversaGaussJordan(A, n, inv); break;
                    case "7":  RangoMatriz(A, n); break;
                    case "8":  ResolverSistema(A, n, b, x); break;
                    case "9":  FactorizacionLU(A, n, L, U); break;
                    case "10": ResolverLU(A, n, L, U, b, x); break;
                    case "11": Cholesky(A, n, L); break;
                    case "12": ResolverCholesky(A, n, L, b, x); break;
                    case "13": FactorizacionQR(A, n, Q, R); break;
                    case "14": Jacobi(A, n, b, x, x0); break;
                    case "15": GaussSeidel(A, n, b, x); break;
                    case "16": PotenciaIterada(A, n, x0); break;
                    case "17": JacobiEigen(A, n, eigvals, V); break;
                    case "18": SVDSimplificado(A, n, S); break;
                    case "19": GuardarMatriz(A, n); break;
                    case "20": CargarMatriz(A); break;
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
