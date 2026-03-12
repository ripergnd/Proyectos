import java.util.ArrayList;
import java.util.List;

public class OpcionesCliente {                                               //Creamos esta clase para manejar los metodos y la colección.


    List<Cliente> listaClientes = new ArrayList<>();                                //Creamos la lista de clientes como List para poder cambiar a otro tipo de lista sin cambiar todo el codigo.

    public void agregarCliente(Cliente cliente) {                                   //Metodo para añadir los clientes a la coleccion.
        listaClientes.add(cliente);
    }

    public void mostrarClientes() {                                                 //Metodo para mostrar los clientes de la coleccion
        if (listaClientes.isEmpty()) {
            System.out.println("No hay ningun cliente a la lista");
            return;
        }
        for (Cliente c : listaClientes) {
            System.out.println(c);
        }
    }

    public Cliente buscarPorId(int id) {                                                //Metodo de buscar por ID para luego poder eliminar o actualizar los clientes en base a su ID,
        // ya que si fuera segun nombre habrian más problemas si se llamarian igual
        for (Cliente c : listaClientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    void eliminarCliente(int id) {                                                       //Metodo para poder eliminar a un cliente segun su ID.
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {                                                        //Un if para si no se introduce la ID corespondentie salga un mensaje de que no se encuentra al cliente.
            throw new RuntimeException("Cliente no encontrado");
        }
        listaClientes.remove(cliente);
    }

    public void buscarPorCiudad(String ciudad) {                                        //Metodo para buscar un cliente segun el nombre de la ciudad.
        boolean encontrado = false;
        for (Cliente c : listaClientes) {
            if (c.getCiudad().equalsIgnoreCase(ciudad)) {                                //Este if me busca la ciudad que sea igual a la ciudad que escribas sin importar los espacios de los lados (o eso he entendido al leer que hacia)
                System.out.println(c);
                encontrado = true;

            }
        }
        if (!encontrado) {
            System.out.println("No se enontraron clientes en la ciudad seleccionada");
        }
    }

    public void actualizarCliente(int id, String nuevoNombre, String nuevoApellido, String nuevoSexo, String nuevaCiudad, String nuevaFechaDeNacimiento, String nuevoNumeroDeTelefono, String nuevoCorreoElecronico) {

        //Metodo de actualizar el cliente seleccionandolo por su ID y editando todo sus datos de cero.
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            System.out.println("Cliente no encontrado");
            return;
        }
        cliente.setNombre(nuevoNombre);
        cliente.setApellido(nuevoApellido);
        cliente.setSexo(nuevoSexo);
        cliente.setCiudad(nuevaCiudad);
        cliente.setFechaDeNacimiento(nuevaFechaDeNacimiento);
        cliente.setNumeroDeTelefono(nuevoNumeroDeTelefono);
        cliente.setCorreoElectronico(nuevoCorreoElecronico);
    }
}