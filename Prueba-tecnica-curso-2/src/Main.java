import entities.Vuelo;
import utils.FiltroDeVuelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    //Fechas definidas
         public static LocalDate fechaInicio = LocalDate.of(2026,4,1);
         //public static LocalDate fechaInicio = null;
        public static LocalDate fechaFinal = LocalDate.of(2026,5,10);
         //public static LocalDate fechaFinal = null;




    public static void main(String[] args) {


        //Lista de vuelos
        List<Vuelo> vuelos = List.of(
                new Vuelo(1,"V-001","Vueling","Barcelona","Roma",LocalDate.of(2026,3,20),LocalDate.of(2026,3,21)),
                new Vuelo(2,"V-002","Vueling","Madrid","Paris",LocalDate.of(2026,3,22),LocalDate.of(2026,3,23)),
                new Vuelo(3,"V-003","Volotea","Frankfurt","Bucarest",LocalDate.of(2026,3,2),LocalDate.of(2026,3,3)),
                new Vuelo(4,"A-004","Air Nostrum","Helsinki","Estambul",LocalDate.of(2026,3,12),LocalDate.of(2026,3,13)),
                new Vuelo(5,"I-005","Iberia","Málaga","Tallin",LocalDate.of(2026,6,4),LocalDate.of(2026,6,5)),
                new Vuelo(6,"Q-006","Qatar Airways ","Budapest","Tokyo",LocalDate.of(2026,4,7),LocalDate.of(2026,4,9)),
                new Vuelo(7,"R-007","Ryanair","Lisbon","Stockholm",LocalDate.of(2026,4,16),LocalDate.of(2026,4,17)),
                new Vuelo(8,"E-008","EasyJet","Miconos","Londres",LocalDate.of(2026,6,19),LocalDate.of(2026,6,20)),
                new Vuelo(9,"S-009","SWISS International Air Lines","Basilea","Bangkok",LocalDate.of(2026,5,1),LocalDate.of(2026,5,4)),
                new Vuelo(10,"B-010","British Airways","Barcelona","Roma",LocalDate.of(2026,5,26),LocalDate.of(2026,5,27)));



        // CASO 1: ambas fechas
        System.out.println("----- CASO 1: Entre fechaInicio y fechaFin -----");
        System.out.println(" ");
        System.out.println("Tabla   " + " -  |" + "Vuelo" + "| -  |" + "empresa" + "| -  |" + "Salida" + "| -  |" + "Destino" + "| -  |" + "Fecha de Salida" + "| -  |" + "Fecha de Llegada|");
        System.out.println(" ");
        FiltroDeVuelos.filtrarVuelos(vuelos, fechaInicio, fechaFinal)
                .forEach(System.out::println);
        System.out.println(" ");


        // CASO 2: solo fechaInicioç
        System.out.println("\n----- CASO 2: Desde fechaInicio -----");
        System.out.println(" ");
        System.out.println("Tabla   " + " -  |" + "Vuelo" + "| -  |" + "empresa" + "| -  |" + "Salida" + "| -  |" + "Destino" + "| -  |" + "Fecha de Salida" + "| -  |" + "Fecha de Llegada|");
        System.out.println(" ");
        FiltroDeVuelos.filtrarVuelos(vuelos, fechaInicio, null)
                .forEach(System.out::println);
        System.out.println(" ");


        // CASO 3: solo fechaFin
        System.out.println("\n----- CASO 3: Hasta fechaFin -----");
        System.out.println(" ");
        System.out.println("Tabla   " + " -  |" + "Vuelo" + "| -  |" + "empresa" + "| -  |" + "Salida" + "| -  |" + "Destino" + "| -  |" + "Fecha de Salida" + "| -  |" + "Fecha de Llegada|");
        System.out.println(" ");
        FiltroDeVuelos.filtrarVuelos(vuelos, null, fechaFinal)
                .forEach(System.out::println);
        System.out.println(" ");


        // CASO 4: sin fechas
        System.out.println("\n----- CASO 4: Todos los vuelos -----");
        System.out.println(" ");
        System.out.println("Tabla   " + " -  |" + "Vuelo" + "| -  |" + "empresa" + "| -  |" + "Salida" + "| -  |" + "Destino" + "| -  |" + "Fecha de Salida" + "| -  |" + "Fecha de Llegada|");
        System.out.println(" ");
        FiltroDeVuelos.filtrarVuelos(vuelos, null, null)
                .forEach(System.out::println);
    }



}