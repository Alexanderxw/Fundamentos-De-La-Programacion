using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class DistanciaRecorrida {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Introduce la velocidad promedio en km/h: ");
        double velocidad = double.Parse(Console.ReadLine());

        Console.Write("Introduce el tiempo del recorrido en horas: ");
        double tiempo = double.Parse(Console.ReadLine());

        double distancia = velocidad * tiempo;

        Console.WriteLine("La distancia recorrida fue " + distancia + " km");
    }
}
