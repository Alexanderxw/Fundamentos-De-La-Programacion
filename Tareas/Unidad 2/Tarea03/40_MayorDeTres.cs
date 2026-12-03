using System;

public class MayorDeTres {
    static void Main(string[] args) {
        double n1, n2, n3, mayor;

        Console.Write("Introduce el primer numero: ");
        n1 = double.Parse(Console.ReadLine());
        Console.Write("Introduce el segundo numero: ");
        n2 = double.Parse(Console.ReadLine());
        Console.Write("Introduce el tercer numero: ");
        n3 = double.Parse(Console.ReadLine());

        if (n1 >= n2 && n1 >= n3) {
            mayor = n1;
        } else if (n2 >= n1 && n2 >= n3) {
            mayor = n2;
        } else {
            mayor = n3;
        }

        Console.WriteLine("El numero mayor es: " + mayor);
    }
}
