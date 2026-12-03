using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class VentaConIva {

    static void Main(string[] args)  {
InputStreamReader(System.in));

        Console.Write("Cantidad vendida: ");
        int cantidad = int.Parse(Console.ReadLine());

        Console.Write("Precio unitario: ");
        double precioUnitario = double.Parse(Console.ReadLine());

        double subtotal = cantidad * precioUnitario;
        double iva = subtotal * 0.16;
        double total = subtotal + iva;

        Console.WriteLine("El subtotal es: " + subtotal);
        Console.WriteLine("El iva es: " + iva);
        Console.WriteLine("El total es: " + total);
    }
}
