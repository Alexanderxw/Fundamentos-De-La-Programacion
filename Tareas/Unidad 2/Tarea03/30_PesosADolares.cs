using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class PesosADolares {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce el valor del dolar: ");
        double vdolar = double.Parse(Console.ReadLine());

        Console.Write("Cuantos pesos vas a convertir: ");
        double pconvertir = double.Parse(Console.ReadLine());

        double ndolares = pconvertir / vdolar;

        Console.WriteLine(pconvertir + " pesos son " + ndolares + " dolares");
    }
}
