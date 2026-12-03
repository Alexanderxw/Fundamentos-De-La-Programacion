using System;

public class AreaCono {
    static void Main(string[] args) {
        double radio, generatriz, altura;
        double aBase, aLado, aTotal, volumen;
        final double PI = Math.PI;

            Console.WriteLine("Ingresa el radio del cono: ");
            radio = double.Parse(Console.ReadLine());
            Console.WriteLine("Ingresa la generatriz del cono: ");
            generatriz = double.Parse(Console.ReadLine());
            Console.WriteLine("Ingresa la altura del cono: ");
            altura = double.Parse(Console.ReadLine());

            aBase = PI * (radio * radio);
            aLado = PI * radio * generatriz;
            aTotal = aBase + aLado;
            volumen = (aBase * altura) / 3;

            Console.WriteLine("El área de la base es: " + aBase);
            Console.WriteLine("El área lateral es: " + aLado);
            Console.WriteLine("El área total es: " + aTotal);
            Console.WriteLine("El volumen es: " + volumen);
     }
}
