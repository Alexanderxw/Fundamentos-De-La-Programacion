using System;

public class KmAMillas {
     static void Main(string[] args) {
         double kilometros, millas;

          Console.WriteLine("Ingrese la distancia en kilómetros: ");
          kilometros = double.Parse(Console.ReadLine());

          millas = kilometros * 0.621371;

          Console.WriteLine("La distancia equivalente en millas es: " + millas);
     }
}
