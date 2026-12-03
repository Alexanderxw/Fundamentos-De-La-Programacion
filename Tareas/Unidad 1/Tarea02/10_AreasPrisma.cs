using System;

public class AreasPrisma {
    static void Main(string[] args) {
        double perimetro, apotema, altura, aTotal, aLateral, aBase;

           Console.WriteLine("Ingresa el perimetro de la Base: ");
           perimetro = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la apotema: ");
           apotema = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la altura: ");
           altura = double.Parse(Console.ReadLine());

           aBase = (perimetro * apotema) / 2;
           aLateral = (perimetro * altura) / 2;
           aTotal = (2 * aBase) + aLateral;

           Console.WriteLine("El área de la base es: " + aBase);
           Console.WriteLine("El área lateral es: " + aLateral);
           Console.WriteLine("El área total es: " + aTotal);
     }
}
