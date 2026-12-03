using System;

public class SegundosPorDia {
    static void Main(string[] args) {
        double dias, segundos;

           Console.WriteLine("Ingrese los días: ");
           dias = double.Parse(Console.ReadLine());

           segundos = dias * 24 * 60 * 60;

           Console.WriteLine("Los días: " + dias);
           Console.WriteLine("Son equivalentes a: " + segundos + " segundos.");
     }
}
