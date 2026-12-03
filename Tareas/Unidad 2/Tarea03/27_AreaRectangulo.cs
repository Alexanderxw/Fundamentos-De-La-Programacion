using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class AreaRectangulo {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce la base: ");
        double base = double.Parse(Console.ReadLine());

        Console.Write("Introduce la altura: ");
        double altura = double.Parse(Console.ReadLine());

        double area = base * altura;

        Console.WriteLine("El area es = " + area);
    }
}
