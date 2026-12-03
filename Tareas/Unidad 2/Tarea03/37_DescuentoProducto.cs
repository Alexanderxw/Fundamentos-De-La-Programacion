using System;

public class DescuentoProducto {
    static void Main(string[] args) {
        double precio;
        double porcentaje;
        double descuento;
        double totalPagar;

        Console.Write("Ingrese el precio del producto: ");
        precio = double.Parse(Console.ReadLine());
        Console.Write("Ingrese el porcentaje de descuento: ");
        porcentaje = double.Parse(Console.ReadLine());

        descuento = precio * (porcentaje / 100);
        totalPagar = precio - descuento;

        Console.WriteLine("El descuento es: " + descuento);
        Console.WriteLine("El total a pagar es: " + totalPagar);
    }
}
