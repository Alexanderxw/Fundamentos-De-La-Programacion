using System;

public class MontoCapital {
    static void Main(string[] args) {
        double capital, interes, monto;

           Console.WriteLine("Ingrese el capital: ");
           capital = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingrese la tasa de interés: ");
           interes = double.Parse(Console.ReadLine());

           monto = capital * (1 + (interes / 100));

           Console.WriteLine("El monto es: " + monto);
     }
}
