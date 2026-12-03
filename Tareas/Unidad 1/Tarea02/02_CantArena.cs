using System;

public class CantArena {
    static void Main(string[] args) {
        double metros, largo, ancho, arena;

            Console.WriteLine("Ingrese el largo de la pared en metros: ");
            largo = double.Parse(Console.ReadLine());
            Console.WriteLine("Ingrese el ancho de la pared en metros: ");
            ancho = double.Parse(Console.ReadLine());

            metros = 0.5;
            arena = largo * ancho * metros;

            Console.WriteLine("La cantidad de arena necesaria es de: " + arena);
     }
}
