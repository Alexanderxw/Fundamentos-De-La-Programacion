using System;

public class AreaCirculoDiametro {
    static void Main(string[] args) {
        double diametro, radio, area, circunferencia;
        final double PI = Math.PI;

           Console.WriteLine("Ingrese el diámetro del círculo: ");
           diametro = double.Parse(Console.ReadLine());

           radio = diametro / 2;
           area = PI * (radio * radio);
           circunferencia = 2 * PI * radio;

           Console.WriteLine("El radio es: " + radio);
           Console.WriteLine("El área es: " + area);
           Console.WriteLine("La circunferencia es: " + circunferencia);
     }
}
