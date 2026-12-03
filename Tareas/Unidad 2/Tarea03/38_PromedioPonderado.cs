using System;

public class PromedioPonderado {
    static void Main(string[] args) {
        final double peso1 = 0.4;
        final double peso2 = 0.6;
        double nota1;
        double nota2;
        double promedio;

        Console.Write("Ingrese la primera calificación (peso 40%): ");
        nota1 = double.Parse(Console.ReadLine());
        Console.Write("Ingrese la segunda calificación (peso 60%): ");
        nota2 = double.Parse(Console.ReadLine());

        promedio = (nota1 * peso1) + (nota2 * peso2);

        Console.WriteLine("El promedio ponderado es: " + promedio);
    }
}
