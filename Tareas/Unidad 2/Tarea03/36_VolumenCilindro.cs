using System;

public class VolumenCilindro {
    static void Main(string[] args) {
        final double PI = 3.14159265358979323846;
        double radio;
        double altura;
        double aBase;
        double aLateral;
        double aTotal;
        double volumen;

        Console.Write("Ingrese el radio del cilindro: ");
        radio = double.Parse(Console.ReadLine());
        Console.Write("Ingrese la altura del cilindro: ");
        altura = double.Parse(Console.ReadLine());

        aBase = PI * (radio * radio);
        aLateral = 2 * PI * radio * altura;
        aTotal = aLateral + (2 * aBase);
        volumen = aBase * altura;

        Console.WriteLine("El área de la base es: " + aBase);
        Console.WriteLine("El área lateral es: " + aLateral);
        Console.WriteLine("El área total es: " + aTotal);
        Console.WriteLine("El volumen del cilindro es: " + volumen);
    }
}
