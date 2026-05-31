import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Cafeteria implements CrudPedido {
    private String nombreCafeteria;
    private HashSet<Cliente> clientes;
    private Map<String, Double> mapaPedidos;

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
        this.clientes = new HashSet<>();
        this.mapaPedidos = new HashMap<>();
    }

    public boolean registrarCliente(Cliente cliente) {
        if (clientes.add(cliente)) {
            System.out.println("Cliente registrado correctamente.");
            return true;
        }

        System.out.println("Error: cliente duplicado.");
        return false;
    }

    public void mostrarClientes() {

        if(clientes.isEmpty()) {
            System.out.println("No existen clientes registrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    public Cliente buscarClientePorCodigo(String codigoCliente) {
        for (Cliente cliente : clientes) {
            if(cliente.getCodigoCliente().equalsIgnoreCase(codigoCliente)) {
                return cliente;
            }
        }

        return null;
    }

    @Override
    public void registrarPedido(String codigoCliente, double consumo) {
        Cliente cliente = buscarClientePorCodigo(codigoCliente);

        if (cliente == null) {
            System.out.println("Error: el cliente no existe.");
            return;
        }

        if (consumo <= 0) {
            System.out.println("Error: el consumo debe ser mayor a 0");
            return;
        }

        mapaPedidos.put(codigoCliente, consumo);

        System.out.println("Pedido registrado correctamente");
    }

    @Override
    public void actualizarPedido(String correo, double nuevoConsumo) {
        if (!mapaPedidos.containsKey(correo)) {
            System.out.println("Error: pedido inexistente.");
            return;
        }

        if (nuevoConsumo <= 0) {
            System.out.println("Error: el consumo debe ser mayor a cero.");
            return;
        }

        mapaPedidos.put(correo, nuevoConsumo);

        System.out.println("Pedido actualizado exitosamente.");
    }

    @Override
    public void eliminarPedido(String correo) {
        if(!mapaPedidos.containsKey(correo)) {
            System.out.println("Error: pedido inexistente");
            return;
        }

        mapaPedidos.remove(correo);

        System.out.println("Pedido eliminado correctamente.");
    }

    @Override
    public double promedioConsumo() {
        if ( mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
        }

        double suma = 0;

        for (double consumo : mapaPedidos.values()) {
            suma += consumo;
        }

        return suma / mapaPedidos.size();
    }

    @Override
    public void mejorCliente() {
        if(mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        String correoMayor = "";
        double mayorConsumo = Double.MIN_VALUE;

        for (Map.Entry<String, Double> entry : mapaPedidos.entrySet()) {
            if (entry.getValue() > mayorConsumo) {
                mayorConsumo = entry.getValue();
                correoMayor = entry.getKey();
            }
        }

        Cliente cliente = buscarClientePorCodigo(correoMayor);

        System.out.println("Mejor cliente");

        if (cliente != null) {
            System.out.println(cliente);
        }

        System.out.println("Consumo: $" + mayorConsumo);
    }

    public void mostrarPedidos() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        System.out.println("Pedidos registrados");

        for (Map.Entry<String, Double> entry : mapaPedidos.entrySet()) {
            System.out.println("Correo: " + entry.getKey() + " | Consumo: $" + entry.getValue());
        }
    }

    public String getNombreCafeteria() {
        return nombreCafeteria;
    }

    public void setNombreCafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
    }

    public HashSet<Cliente> getClientes() {
        return clientes;
    }

    public Map<String, Double> getMapaPedidos() {
        return mapaPedidos;
    }
}
