using System;

public class InteresSimple {
    static void Main(string[] args) {
        double capital;
        double tasa;
        double tiempo;
        double interes;
        double monto;

        Console.Write("Ingrese el capital inicial: ");
        capital = double.Parse(Console.ReadLine());
        Console.Write("Ingrese la tasa de interés anual (%): ");
        tasa = double.Parse(Console.ReadLine());
        Console.Write("Ingrese el tiempo en años: ");
        tiempo = double.Parse(Console.ReadLine());

        interes = (capital * tasa * tiempo) / 100;
        monto = capital + interes;

        Console.WriteLine("El interés generado es: " + interes);
        Console.WriteLine("El monto final es: " + monto);
    }
}
