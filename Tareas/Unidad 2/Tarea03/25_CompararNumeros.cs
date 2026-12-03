using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class CompararNumeros {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce el primer numero: ");
        int numero1 = int.Parse(Console.ReadLine());

        Console.Write("Introduce el segundo numero: ");
        int numero2 = int.Parse(Console.ReadLine());

        if (numero1 >= numero2) {
            if (numero1 == numero2) {
                 Console.WriteLine("Los numeros " + numero1 + " y " + numero2 + " son
iguales");
            } else {
                 Console.WriteLine(numero1 + " es el mayor de los dos");
            }
        } else {
            Console.WriteLine(numero2 + " es el mayor de los dos");
        }
    }
}
