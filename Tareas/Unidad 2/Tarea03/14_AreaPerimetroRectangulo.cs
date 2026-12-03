using System;

public class AreaPerimetroRectangulo {
    static void Main(string[] args) {
        double base, altura, area, perimetro;

           Console.WriteLine("Ingrese la base del rectángulo: ");
           base = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingrese la altura del rectángulo: ");
           altura = double.Parse(Console.ReadLine());

           area = base * altura;
           perimetro = 2 * (base + altura);

           Console.WriteLine("El área es: " + area);
           Console.WriteLine("El perímetro es: " + perimetro);
     }
}
