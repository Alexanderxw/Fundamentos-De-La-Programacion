using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class PromedioCalificaciones {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce la calificacion 1: ");
        int c1 = int.Parse(Console.ReadLine());

        Console.Write("Introduce la calificacion 2: ");
        int c2 = int.Parse(Console.ReadLine());

        Console.Write("Introduce la calificacion 3: ");
        int c3 = int.Parse(Console.ReadLine());

        double promedio = (c1 + c2 + c3) / 3.0;

        Console.WriteLine("El promedio es = " + promedio);
    }
}
