using System;

public class GananciaInversion {
    static void Main(string[] args) {
        int dias;
        double capital, ganancia, interes;

          Console.WriteLine("Ingrese el monto a invertir: ");
          capital = double.Parse(Console.ReadLine());
          Console.WriteLine("Ingrese el número de días del mes: ");
          dias = int.Parse(Console.ReadLine());

          interes = 0.02;
          ganancia = capital * dias * interes;

          Console.WriteLine("La ganancia es: " + ganancia);
    }
}
