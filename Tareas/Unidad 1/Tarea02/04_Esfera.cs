using System;

public class Esfera {
    static void Main(string[] args) {
        double area, volumen, radio;
        const double PI = Math.PI;

           Console.WriteLine("Introduzca el valor del radio: ");
           radio = double.Parse(Console.ReadLine());

           area = (4 * PI) * (radio * radio);
           volumen = ((4 * PI) * ((radio * radio) * radio)) / 3;

           Console.WriteLine("El área de la esfera es: " + area);
           Console.WriteLine("El volumen de la esfera es: " + volumen);
     }
}
