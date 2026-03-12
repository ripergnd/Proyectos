package utils;

import entities.Vuelo;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class FiltroDeVuelos {

    public static List<Vuelo> filtrarVuelos (List<Vuelo> vuelos, LocalDate fechaInicio, LocalDate fechaFinal) {

        return vuelos.stream()                                //Uso de Stream para usar el .filter


                .filter(vuelo -> {                      //Hacer el filtraje de los vuelos segun las condiciones pedidas.

                    LocalDate fecha = vuelo.getFechaSalida();

                    if (fechaInicio == null && fechaFinal == null) {
                        return true;
                    }

                    if (fechaInicio == null) {
                        return !fecha.isAfter(fechaFinal);
                    }

                    if (fechaFinal == null) {
                        return !fecha.isBefore(fechaInicio);
                    }

                    return !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFinal);
                })
                .sorted(Comparator.comparing(Vuelo::getFechaSalida))                //Ordenamos la lista por fecha de salida
                .collect(Collectors.toList());                                      //Nos devuelve la nueva lista

    }
}
