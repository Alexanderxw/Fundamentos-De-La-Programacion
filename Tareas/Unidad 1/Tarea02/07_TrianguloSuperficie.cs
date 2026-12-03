using System;

public class TrianguloSuperficie {
    static void Main(string[] args) {
        double x1, x2, x3, y1, y2, y3, area;

           Console.WriteLine("Ingresa la cordenada de x1: ");
           x1 = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la cordenada de y1: ");
           y1 = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la cordenada de x2: ");
           x2 = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la cordenada de y2: ");
           y2 = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la cordenada de x3: ");
           x3 = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingresa la cordenada de y3: ");
           y3 = double.Parse(Console.ReadLine());

        area = (((x1 * y2) + (x2 * y3) + (x3 * y1)) - ((x1 * y3) + (x3 * y2) + (x2
* y1))) / 2;

           Console.WriteLine("El área del triángulo es: " + area);
     }
}
