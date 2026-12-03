using System;

// Nota: la entrada de datos se realiza con BufferedReader / InputStreamReader; no se utiliza la clase Scanner.

public class MuroLadrillosCastillos {

    static void Main(string[] args)  {
InputStreamReader(System.in));

           Console.Write("Introduce la longitud del muro (X) en metros: ");
           double lMuro = double.Parse(Console.ReadLine());

           Console.Write("Introduce la altura del muro (Y) en metros: ");
           double aMuro = double.Parse(Console.ReadLine());

           Console.Write("Introduce el numero de castillos (N): ");
           double n = double.Parse(Console.ReadLine());

           Console.Write("Introduce la longitud de cada castillo (P) en metros: ");
           double pCastillo = double.Parse(Console.ReadLine());

           Console.Write("Introduce el largo del ladrillo en metros: ");
           double largoLadrillo = double.Parse(Console.ReadLine());

           Console.Write("Introduce la altura del ladrillo en metros: ");
           double altoLadrillo = double.Parse(Console.ReadLine());

           Console.Write("Introduce el espesor de la junta horizontal en metros: ");
           double juntaH = double.Parse(Console.ReadLine());

           Console.Write("Introduce el espesor de la junta vertical en metros: ");
           double juntaV = double.Parse(Console.ReadLine());

           double areaMuro = lMuro * aMuro;
           double areaCastillos = n * pCastillo * aMuro;
           double areaNeta = areaMuro - areaCastillos;
           double areaLadrilloJunta = (altoLadrillo + juntaH) * (largoLadrillo +
juntaV);
           double numLadrillos = areaNeta / areaLadrilloJunta;

           Console.WriteLine("El area del muro es: " + areaMuro + " m2");
           Console.WriteLine("El area ocupada por los castillos es: " + areaCastillos +
" m2");
           Console.WriteLine("El area neta a cubrir con ladrillo es: " + areaNeta + "
m2");
           Console.WriteLine("El numero de ladrillos necesarios es: " + numLadrillos);
    }
}
