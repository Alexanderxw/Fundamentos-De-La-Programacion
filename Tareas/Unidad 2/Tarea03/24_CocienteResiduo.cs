using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class CocienteResiduo {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce el valor de divisor: ");
        int divisor = int.Parse(Console.ReadLine());

        Console.Write("Introduce el valor del dividendo: ");
        int dividendo = int.Parse(Console.ReadLine());

        int residuo = dividendo;
        int ciclo = 0;

        do {
            residuo = residuo - divisor;
            ciclo = ciclo + 1;
        } while (divisor <= residuo);

        Console.WriteLine("El cociente = " + ciclo + " residuo " + residuo);
    }
}
