import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PatronesMatriz20x20_Parte2 {

    static String[][] matriz = new String[20][20];
    static final BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));

    // ============================================================
    // FUNCIONES DEL CAPITULO 3 (E/S Y MENUS)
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

    // ============================================================
    // UTILIDADES DE LA MATRIZ
    // ============================================================

    public static void LimpiarMatriz(String[][] m) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                m[i][j] = " ";
            }
        }
    }

    public static void MostrarMatriz(String[][] m) {
        System.out.println();
        System.out.println("+----------------------------------------+");
        for (int i = 0; i < 20; i++) {
            System.out.print("|");
            for (int j = 0; j < 20; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+----------------------------------------+");
        System.out.println();
    }

    // ============================================================
    // ALGORITMOS DE PATRONES (1 - 10)
    // ============================================================

    public static void CruzRellena(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if ((i >= 8 && i <= 10) || (j >= 8 && j <= 10)) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Cruz rellena generada.");
        MostrarMatriz(m);
    }

    public static void CruzHueca(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if ((i == 8 || i == 10) && (j >= 2 && j <= 17)) {
                    m[i][j] = "*";
                }
                if ((j == 8 || j == 10) && (i >= 2 && i <= 17)) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Cruz hueca generada.");
        MostrarMatriz(m);
    }

    public static void TableroAjedrez(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if ((i + j) % 2 == 0) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Tablero de ajedrez generado.");
        MostrarMatriz(m);
    }

    public static void LineasHorizontales(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            if (i % 3 == 0) {
                for (int j = 0; j < 20; j++) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Lineas horizontales generado.");
        MostrarMatriz(m);
    }

    public static void LineasVerticales(String[][] m) {
        LimpiarMatriz(m);
        for (int j = 0; j < 20; j++) {
            if (j % 3 == 0) {
                for (int i = 0; i < 20; i++) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Lineas verticales generado.");
        MostrarMatriz(m);
    }

    public static void MarcoDoble(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (i == 0 || i == 19 || j == 0 || j == 19) {
                    m[i][j] = "*";
                }
                if (i == 3 || i == 16 || j == 3 || j == 16) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Marco doble generado.");
        MostrarMatriz(m);
    }

    public static void FlechaDerecha(String[][] m) {
        LimpiarMatriz(m);
        int centro = 9;
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= i; j++) {
                m[centro - (i - j)][19 - i] = "*";
                m[centro + (i - j)][19 - i] = "*";
            }
        }
        for (int j = 0; j < 15; j++) {
            m[centro][j] = "*";
            m[centro - 1][j] = "*";
            m[centro + 1][j] = "*";
        }
        System.out.println("Patron: Flecha derecha generada.");
        MostrarMatriz(m);
    }

    public static void Circulo(String[][] m) {
        LimpiarMatriz(m);
        double cx = 9.5;
        double cy = 9.5;
        double r = 8.0;
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                double d = Math.sqrt(Math.pow(i - cx, 2) + Math.pow(j - cy, 2));
                if (d >= r - 0.6 && d <= r + 0.6) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Circulo generado.");
        MostrarMatriz(m);
    }

    public static void EspiralCuadrada(String[][] m) {
        LimpiarMatriz(m);
        int top = 0;
        int bottom = 19;
        int left = 0;
        int right = 19;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                m[top][j] = "*";
            }
            for (int i = top + 1; i <= bottom; i++) {
                m[i][right] = "*";
            }
            if (top < bottom) {
                for (int j = right - 1; j >= left; j--) {
                    m[bottom][j] = "*";
                }
            }
            if (left < right) {
                for (int i = bottom - 1; i >= top + 1; i--) {
                    m[i][left] = "*";
                }
            }
            top += 2;
            bottom -= 2;
            left += 2;
            right -= 2;
        }
        System.out.println("Patron: Espiral cuadrada generada.");
        MostrarMatriz(m);
    }

    public static void Corazon(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                double x = ((j + 1) - 10.5) / 6.0;
                double y = -((i + 1) - 8.0) / 6.0;
                if (Math.pow(x * x + y * y - 1.0, 3) - x * x * Math.pow(y, 3) <= 0.0) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Corazon generado.");
        MostrarMatriz(m);
    }

    // ============================================================
    // MODELO DE SISTEMA DE MENU (CAPITULO 4)
    // ============================================================

    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "1. Cruz (+) rellena",
            "2. Cruz hueca (contorno)",
            "3. Tablero de ajedrez",
            "4. Lineas horizontales alternas",
            "5. Lineas verticales alternas",
            "6. Marco doble (borde + borde interno)",
            "7. Flecha hacia la derecha",
            "8. Circulo aproximado",
            "9. Espiral cuadrada",
            "10. Corazon",
            "11. Mostrar matriz actual",
            "0. Salir"
        };

        String opcion = "-1";
        do {
            opcion = DesplegarMenu("===== MENU DE PATRONES (PARTE 2) =====", opciones);
            if (opcion == null) {
                System.out.println("Opcion incorrecta.");
            } else {
                switch (opcion) {
                    case "1":  CruzRellena(matriz); break;
                    case "2":  CruzHueca(matriz); break;
                    case "3":  TableroAjedrez(matriz); break;
                    case "4":  LineasHorizontales(matriz); break;
                    case "5":  LineasVerticales(matriz); break;
                    case "6":  MarcoDoble(matriz); break;
                    case "7":  FlechaDerecha(matriz); break;
                    case "8":  Circulo(matriz); break;
                    case "9":  EspiralCuadrada(matriz); break;
                    case "10": Corazon(matriz); break;
                    case "11": MostrarMatriz(matriz); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion."); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        LimpiarMatriz(matriz);
        MenuPrincipal();
    }
}
