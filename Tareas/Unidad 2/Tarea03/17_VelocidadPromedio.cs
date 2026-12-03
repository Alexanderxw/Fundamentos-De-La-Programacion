using System;

public class VelocidadPromedio {
    static void Main(string[] args) {
        double distancia, tiempo, velocidad;

          Console.WriteLine("Ingrese la distancia recorrida en km: ");
          distancia = double.Parse(Console.ReadLine());
          Console.WriteLine("Ingrese el tiempo empleado en horas: ");
          tiempo = double.Parse(Console.ReadLine());

          velocidad = distancia / tiempo;

          Console.WriteLine("La velocidad promedio es: " + velocidad);
    }
}
