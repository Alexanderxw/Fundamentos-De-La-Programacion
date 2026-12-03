using System;

public class PromedioCalificaciones {
    static void Main(string[] args) {
        double nota1, nota2, nota3, promedio;

          Console.WriteLine("Ingrese la primera calificación: ");
          nota1 = double.Parse(Console.ReadLine());
          Console.WriteLine("Ingrese la segunda calificación: ");
          nota2 = double.Parse(Console.ReadLine());
          Console.WriteLine("Ingrese la tercera calificación: ");
          nota3 = double.Parse(Console.ReadLine());

          promedio = (nota1 + nota2 + nota3) / 3;

          Console.WriteLine("El promedio es: " + promedio);
    }
}
