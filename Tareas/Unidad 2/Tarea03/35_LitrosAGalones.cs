using System;

public class LitrosAGalones {
    static void Main(string[] args) {
        double litros;
        double galones;

        Console.Write("Ingrese la cantidad de litros: ");
        litros = double.Parse(Console.ReadLine());

        galones = litros * 0.264172;

        Console.WriteLine("La cantidad equivalente en galones es: " + galones);
    }
}
