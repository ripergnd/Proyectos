package entities;


import java.time.LocalDate;

public class Vuelo {

    int id;
    String nombreVuelo;
    String empresa;
    String lugarSalida;
    String lugarLlegada;
    LocalDate fechaSalida;
    LocalDate fechaLlegada;


    //Constructor
    public Vuelo(int id, String nombreVuelo, String empresa, String lugarSalida, String lugarLlegada, LocalDate fechaSalida, LocalDate fechaLlegada) {
        this.id = id;
        this.nombreVuelo = nombreVuelo;
        this.empresa = empresa;
        this.lugarSalida = lugarSalida;
        this.lugarLlegada = lugarLlegada;
        this.fechaSalida = fechaSalida;
        this.fechaLlegada = fechaLlegada;
    }

    //Getters

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }




    //To String

    @Override
    public String toString() {
        return "Vuelo: " + id +
                "  -  |" + nombreVuelo +
                "|  -  |" + empresa +
                "|  -  |" + lugarSalida +
                "|  ->  |" + lugarLlegada +
                "|  -  |" + fechaSalida +
                "|  -  |" + fechaLlegada + "|" ;
    }
}
