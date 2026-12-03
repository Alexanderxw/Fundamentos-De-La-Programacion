using System;

public class PropinaRestaurante {
    static void Main(string[] args) {
        double consumo, porcentajePropina, propina, total;

           Console.WriteLine("Ingrese el consumo: ");
           consumo = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingrese el porcentaje de propina: ");
           porcentajePropina = double.Parse(Console.ReadLine());

           propina = consumo * (porcentajePropina / 100);
           total = consumo + propina;

           Console.WriteLine("La propina es: " + propina);
           Console.WriteLine("El total a pagar es: " + total);
     }
}
