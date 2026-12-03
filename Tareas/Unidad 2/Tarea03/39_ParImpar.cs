using System;

public class ParImpar {
    static void Main(string[] args) {
        int numero, residuo;

        Console.Write("Introduce un numero entero: ");
        numero = int.Parse(Console.ReadLine());

        residuo = numero % 2;

        if (residuo == 0) {
            Console.WriteLine(numero + " es PAR");
        } else {
            Console.WriteLine(numero + " es IMPAR");
        }
    }
}
