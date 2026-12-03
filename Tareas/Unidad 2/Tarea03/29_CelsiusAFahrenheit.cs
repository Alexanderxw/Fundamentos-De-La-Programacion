using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class CelsiusAFahrenheit {

    static void Main(string[] args)  {
InputStreamReader(System.in));

          Console.Write("Introduce los grados Celsius: ");
          int c = int.Parse(Console.ReadLine());

          double f = (9.0 / 5) * c + 32;

          Console.WriteLine("Los grados Celsius " + c + " a grados Fahrenheit son " +
f);
      }
}
