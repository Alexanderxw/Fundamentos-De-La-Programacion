using System;

public class HexaCubo {
    static void Main(string[] args) {
        double lado, aBase, aLado, aTotal, volumen;

           Console.WriteLine("Ingrese el valor del lado del Hexaedro o Cubo: ");
           lado = double.Parse(Console.ReadLine());

           aBase = lado * lado;
           aLado = 4 * (lado * lado);
           aTotal = 6 * lado * lado;
           volumen = lado * lado * lado;

           Console.WriteLine("El Área de la Base es: " + aBase);
           Console.WriteLine("El Área Lateral es: " + aLado);
           Console.WriteLine("El Área Total es: " + aTotal);
           Console.WriteLine("El Volumen es: " + volumen);
     }
}
