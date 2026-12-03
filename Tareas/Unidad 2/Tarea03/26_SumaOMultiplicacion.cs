using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class SumaOMultiplicacion {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce el primer numero: ");
        int numero1 = int.Parse(Console.ReadLine());

        Console.Write("Introduce el segundo numero: ");
        int numero2 = int.Parse(Console.ReadLine());

        Console.Write("Introduce el tercer numero: ");
        int numero3 = int.Parse(Console.ReadLine());

        int resultado;
        if (numero1 < 0) {
            resultado = numero1 + numero2 + numero3;
        } else {
            resultado = numero1 * numero2 * numero3;
        }

        Console.WriteLine("El resultado es: " + resultado);
    }
}
