using System;

public class AreaTrapecio {
    static void Main(string[] args) {
        double baseMayor;
        double baseMenor;
        double altura;
        double area;

        Console.Write("Ingrese la base mayor del trapecio: ");
        baseMayor = double.Parse(Console.ReadLine());
        Console.Write("Ingrese la base menor del trapecio: ");
        baseMenor = double.Parse(Console.ReadLine());
        Console.Write("Ingrese la altura del trapecio: ");
        altura = double.Parse(Console.ReadLine());

        area = ((baseMayor + baseMenor) * altura) / 2;

        Console.WriteLine("El área del trapecio es: " + area);
    }
}
