using System;

public class IndiceMasaCorporal {
    static void Main(string[] args) {
        double peso, estatura, imc;

          Console.WriteLine("Ingrese el peso en kilogramos: ");
          peso = double.Parse(Console.ReadLine());
          Console.WriteLine("Ingrese la estatura en metros: ");
          estatura = double.Parse(Console.ReadLine());

          imc = peso / (estatura * estatura);

          Console.WriteLine("El índice de masa corporal es: " + imc);
     }
}
