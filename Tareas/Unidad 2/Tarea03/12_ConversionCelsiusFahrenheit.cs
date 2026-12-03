using System;

public class ConversionCelsiusFahrenheit {
    static void Main(string[] args) {
        double celsius, fahrenheit;

          Console.WriteLine("Ingrese la temperatura en grados Celsius: ");
          celsius = double.Parse(Console.ReadLine());

          fahrenheit = (celsius * 9 / 5) + 32;

        Console.WriteLine("La temperatura en grados Fahrenheit es: " +
fahrenheit);
    }
}
