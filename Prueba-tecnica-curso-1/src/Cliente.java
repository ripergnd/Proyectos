public class Cliente {                     //Creamos esta clase para agrupar todos los datos.
    private static int contadorId = 1;            //Ponemos private por el concepto de encapsulamiento (Me costó entender lo que era)
                                                  // y solo se accede con getters y setters, eso protege la información.
    private int id;
    private String nombre ;
    private String apellido;
    private String sexo;
    private String ciudad;
    private String fechaDeNacimiento;
    private String numeroDeTelefono;
    private String correoElectronico;

    public Cliente (String nombre, String apellido, String sexo, String ciudad, String fechaDeNacimiento, String numeroDeTelefono, String correoElectronico) { //Creamos el constructor
        this.id = contadorId++;                                     //Genera una ID unica automaticamente
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.ciudad = ciudad;
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.numeroDeTelefono = numeroDeTelefono;
        this.correoElectronico = correoElectronico;


    }
                                                                     //Creamos los getters y setters necesarios para poder usar los datos
    public int getId() {
        return id;
    }


    public String getCiudad() {
        return ciudad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellidos) {
        this.apellido = apellidos;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setFechaDeNacimiento(String fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public void setNumeroDeTelefono(String numeroDeTelefono) {
        this.numeroDeTelefono = numeroDeTelefono;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    @Override
    public String toString(){                                  //El toString lo utilizé por que me lo decia InteliJ, pero creo que era para que en la salida salga el texto correctamente en sitio de unos numeros y letras.
        return "| ID: | " + id +
                " | Nombre : "+ nombre +
                " | Apellido: "+ apellido +
                " | Sexo: "+ sexo +
                " | Ciudad: "+ ciudad +
                " | Fecha de nacimiento: "+ fechaDeNacimiento +
                " | Numero de telefono: "+ numeroDeTelefono +
                " | Correo electronico: "+ correoElectronico;
    }
}