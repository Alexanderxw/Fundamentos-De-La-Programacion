using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class MaterialLosa {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce la longitud de la losa (X) en metros: ");
        double x = double.Parse(Console.ReadLine());

        Console.Write("Introduce el ancho de la losa (Y) en metros: ");
        double y = double.Parse(Console.ReadLine());

        Console.Write("Introduce el espesor de la losa (N) en metros: ");
        double n = double.Parse(Console.ReadLine());

        double volumenLosa = x * y * n;
        double volCemento = volumenLosa * (1.0 / 6);
        double volArena = volumenLosa * (2.0 / 6);
        double volGrava = volumenLosa * (3.0 / 6);
        double volAgua = volCemento * 0.5;

        Console.WriteLine("El volumen de la losa es: " + volumenLosa + " m3");
        Console.WriteLine("Cemento necesario: " + volCemento + " m3");
        Console.WriteLine("Arena necesaria: " + volArena + " m3");
        Console.WriteLine("Grava necesaria: " + volGrava + " m3");
        Console.WriteLine("Agua necesaria: " + volAgua + " m3");
    }
}
