using System;

public class ConversionDolarPeso {
    static void Main(string[] args) {
        double dolares, tipoCambio, pesos;

         Console.WriteLine("Ingrese la cantidad en dólares: ");
         dolares = double.Parse(Console.ReadLine());
         Console.WriteLine("Ingrese el tipo de cambio: ");
         tipoCambio = double.Parse(Console.ReadLine());

         pesos = dolares * tipoCambio;

         Console.WriteLine("La cantidad equivalente en pesos es: " + pesos);
    }
}
