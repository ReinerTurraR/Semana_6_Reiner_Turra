/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
/**
 *
 * @author Reiner Turra
 */
public class GestorServicios {
    public void mostrarServiciosPrueba() {
        System.out.println("=========================================================================================");
        System.out.println("              LLANQUIHUE TOUR - CATÁLOGO DE SERVICIOS TURÍSTICOS (SEMANA 6)              ");
        System.out.println("=========================================================================================\n");

      
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores de Frutillar y Kuchen Tradicional", 4.5, 4);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del Salmón y Curanto en Angelmó", 5.0, 3);

       
        PaseoLacustre paseo1 = new PaseoLacustre("Navegación Lago Todos los Santos", 3.0, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Travesía Bahía de Puerto Varas", 1.5, "Lancha Techada");

       
        ExcursionCultural excursion1 = new ExcursionCultural("Circuito Colonización Alemana", 4.0, "Museo Colonial Alemán");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio Jesuita e Iglesias Chiloé Continental", 6.0, "Monumento Monte Verde");

      
        System.out.println("--- RUTAS GASTRONÓMICAS ---");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n--- PASEOS LACUSTRES ---");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\n--- EXCURSIONES CULTURALES ---");
        System.out.println(excursion1);
        System.out.println(excursion2);

        System.out.println("\n=========================================================================================");
    }
}
