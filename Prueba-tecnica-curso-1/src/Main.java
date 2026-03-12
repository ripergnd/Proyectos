/*
Debes desarrollar el backend lógico para una aplicación de gestión de clientes. La aplicación debe permitir a los usuarios, a través de un menú en la consola, las siguientes operaciones:


Agregar un nuevo cliente: Los usuarios deben poder ingresar información sobre un nuevo cliente, incluyendo nombre, apellidos, sexo, ciudad, fecha de nacimiento, teléfono, correo electrónico.

Listar todos los clientes: La aplicación debe permitir la visualización de la lista de todos los clientes.

Actualizar información de un cliente: Los usuarios deben poder modificar la información de un cliente existente.

Eliminar un cliente: La aplicación debe permitir eliminar un cliente.

Buscar cliente por ciudad: Los usuarios deben poder buscar clientes por ciudad y ver una lista de los clientes que son de esta ciudad.
*/
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        OpcionesCliente opcionesCliente = new OpcionesCliente();                    //Instanciamos la clase que maneja los metodos.

        Scanner sc = new Scanner(System.in);                                        //Scanner para leer los datos que ingrese el usuario con el teclado.


        int opcion;
        do
        {                                                                        //Usamos do-while para que el prgrama se ejecute al menos una vez.
            System.out.println("-----MENU DE GESTION DE CLIENTES-----");
            System.out.println("1. Agregar nuevos clientes");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Modificar clientes");
            System.out.println("4. Eliminar clientes");
            System.out.println("5. Buscar cliente segun su ciudad");
            System.out.println("0. Salir");
            System.out.println("-------------------------------------");

            try {                                                                    //Un try catch para crear una validacion cuando el usuario intente ingresar letras en sitio de numeros.
                opcion = sc.nextInt();
            } catch (Exception e) {
                opcion = -1;
            }
            sc.nextLine();
            try {                                                                   //Un try catch para evitar que el programa se rompa y para que detecte las validaciones.

                switch (opcion) {                                                        //Usamos un switch para poder elegir que hacer segun la opcion que seleccionemos.
                    case 1:                                                             //En el case 1 hacemos que el usuario nos introduzca los datos del cliente.
                        System.out.println("Agregué un nuevo cliente: ");
                        System.out.println("Nombre: ");
                        String nombre = sc.nextLine();
                        if (nombre.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un nombre al cliente");                //Validacion para que el usuario no deje en blanco la informacion del cliente.
                        System.out.println("Apellido: ");
                        String apellido = sc.nextLine();
                        if (apellido.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un apellido al cliente");
                        System.out.println("Sexo: ");
                        String sexo = sc.nextLine();
                        if (sexo.isEmpty()) throw new IllegalArgumentException("Debe asignarle un sexo al cliente");
                        System.out.println("Ciudad: ");
                        String ciudad = sc.nextLine();
                        if (ciudad.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle una ciudad al cliente");
                        System.out.println("Fecha de nacimiento: ");
                        String fechaDeNacimiento = sc.nextLine();
                        if (fechaDeNacimiento.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle una fecha de nacimiento al cliente");
                        System.out.println("Numero de telefono: ");
                        String numeroDeTelefono = sc.nextLine();
                        if (numeroDeTelefono.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un numero de telefono al cliente");
                        System.out.println("Correo electronico: ");
                        String correoElectronico = sc.nextLine();
                        if (correoElectronico.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un correo electronico al cliente");

                        Cliente cliente = new Cliente(nombre, apellido, sexo, ciudad, fechaDeNacimiento, numeroDeTelefono, correoElectronico);
                        opcionesCliente.agregarCliente(cliente);                                                                            //Llamamos el metodo de agregar el cliente.

                        System.out.println("Cliente agregado.");


                        break;

                    case 2:
                        opcionesCliente.mostrarClientes();              //En el case 2 solo llamamos el metodo de mostrar cuantos clientes hay segun sus ID's para que nuesto usuario pueda ver la cantidad de clientes que ha añadido y sus datos.

                        break;

                    case 3:
                        System.out.println("Ingrese ID del cliente que quiera actualizar:");        //En el case 3 hacemos que el usuario pueda modificar los datos de los clientes segun la ID que seleccione.
                        int actualizarInfo = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();
                        if (nuevoNombre.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un nombre al cliente");
                        System.out.println("Nuevo apellido: ");
                        String nuevoApellido = sc.nextLine();
                        if (nuevoApellido.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un apellido al cliente");
                        System.out.println("Nuevo sexo: ");
                        String nuevoSexo = sc.nextLine();
                        if (nuevoSexo.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un sexo al cliente");
                        System.out.println("Nueva Ciudad: ");
                        String nuevaCiudad = sc.nextLine();
                        if (nuevaCiudad.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle una ciudad al cliente");
                        System.out.println("Nueva fecha de nacimiento: ");
                        String nuevaFechaDeNacimiento = sc.nextLine();
                        if (nuevaFechaDeNacimiento.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle una fecha de nacimiento al cliente");
                        System.out.println("Nuevo numero de telefono: ");
                        String nuevoNumeroDeTelefono = sc.nextLine();
                        if (nuevoNumeroDeTelefono.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un numero de telefono al cliente");
                        System.out.println("Nuevo correo electronico: ");
                        String nuevoCorreoElectronico = sc.nextLine();
                        if (nuevoCorreoElectronico.isEmpty())
                            throw new IllegalArgumentException("Debe asignarle un correo electronico al cliente");
                        //Llamamos el metodo de actualizar los datos del cliente.
                        opcionesCliente.actualizarCliente(actualizarInfo, nuevoNombre, nuevoApellido, nuevoSexo, nuevaCiudad, nuevaFechaDeNacimiento, nuevoNumeroDeTelefono, nuevoCorreoElectronico);
                        System.out.println("Cliente actualizado.");


                        break;

                    case 4:
                        System.out.println("Ingrese la ID del cliente a eliminar: ");               //En el case 4 hacemos que el usuario pueda eliminar cualquier cliente segun si ID.
                        int id = sc.nextInt();
                        opcionesCliente.eliminarCliente(id);                                        //Llamamos el metodo de eliminar un cliente.
                        System.out.println("Cliente eliminado. ");

                        break;

                    case 5:
                        System.out.println("Escriba la ciudad de los clientes que busca: ");        //En el case 5 hacemos que el usuario en base a la ciudad que introduzca le salgan que clientes son de allí.
                        String busqueda = sc.nextLine();

                        opcionesCliente.buscarPorCiudad(busqueda);                                  //Llamamos el metodo de buscar clientes segun sus ciudades.

                        break;

                    case 0:
                        System.out.println("Cerrando Programa.");

                        break;

                    default:                                                                        //Si el usuario introduce un numero que no salga en el menu le saldrá el mensaje siguiente.
                        System.out.println("Opción inválida. ");


                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);                                                                    //El programa se seguira ejecutando hasta que selecciones el numero 0.


        sc.close();
    }
}