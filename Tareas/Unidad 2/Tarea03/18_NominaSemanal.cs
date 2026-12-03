using System;

public class NominaSemanal {
    static void Main(string[] args) {
        double sueldoPorHora, horasTrabajadas, pagoTotal;

           Console.WriteLine("Ingrese el sueldo por hora: ");
           sueldoPorHora = double.Parse(Console.ReadLine());
           Console.WriteLine("Ingrese las horas trabajadas: ");
           horasTrabajadas = double.Parse(Console.ReadLine());

           pagoTotal = sueldoPorHora * horasTrabajadas;

           Console.WriteLine("El pago total de la semana es: " + pagoTotal);
     }
}
