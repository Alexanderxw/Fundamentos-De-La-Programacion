using System;

public class PrismaPentagonal {
    static void Main(string[] args) {
        double perimetro, apotema, altura, aTotal, aLado, aBase, volumen;

            Console.WriteLine("Ingresa el perimetro de la Base: ");
            perimetro = double.Parse(Console.ReadLine());
            Console.WriteLine("Ingresa la apotema: ");
            apotema = double.Parse(Console.ReadLine());
            Console.WriteLine("Ingresa la altura: ");
            altura = double.Parse(Console.ReadLine());

            aBase = (perimetro * apotema) / 2;
            aLado = perimetro * altura;
            aTotal = (2 * aBase) + aLado;
            volumen = aBase * altura;

            Console.WriteLine("El área de la base es: " + aBase);
            Console.WriteLine("El área lateral es: " + aLado);
            Console.WriteLine("El área total es: " + aTotal);
            Console.WriteLine("El volumen del prisma pentagonal es: " + volumen);
      }
}
