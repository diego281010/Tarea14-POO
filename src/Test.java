import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cafeteria cafeteria = new Cafeteria("Smart Cafe");

        int opcion;

        do {
            System.out.println("SMART CAFE");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Registrar pedido");
            System.out.println("4. Actualizar pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("6. Mostrar promedio");
            System.out.println("7. Mejor cliente");
            System.out.println("8. Buscar cliente");
            System.out.println("9. Mostrar pedidos");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    try {
                        System.out.println("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.println("Correo: ");
                        String correo = sc.nextLine();

                        System.out.println("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Código: ");
                        String codigo = sc.nextLine();

                        System.out.println("Membresía (Gold, Silver, Premium): ");
                        String membresia = sc.nextLine();

                        Cliente cliente = new Cliente(nombre, correo, edad, codigo, membresia);
                        cafeteria.registrarCliente(cliente);

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    cafeteria.mostrarClientes();
                    break;

                case 3:
                    System.out.println("Código cliente: ");
                    String codigoPedido = sc.nextLine();

                    System.out.println("Consumo: ");
                    double consumo = sc.nextDouble();
                    sc.nextLine();

                    cafeteria.registrarPedido(codigoPedido, consumo);
                    break;
                case 4:
                    System.out.println("Código cliente: ");
                    String codigoActualizar = sc.nextLine();

                    System.out.println("Nuevo consumo: ");
                    double nuevoConsumo = sc.nextDouble();
                    sc.nextLine();

                    cafeteria.actualizarPedido(codigoActualizar, nuevoConsumo);
                    break;
                case 5:
                    System.out.println("Código cliente: ");
                    String codigoEliminar = sc.nextLine();

                    cafeteria.eliminarPedido(codigoEliminar);
                    break;
                case 6:
                    System.out.println("Promedio: " + cafeteria.promedioConsumo());
                    break;
                case 7:
                    cafeteria.mejorCliente();
                    break;
                case 8:
                    System.out.println("Correo: ");

                    Cliente encontrado = cafeteria.buscarClientePorCodigo(sc.nextLine());

                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 9:
                    cafeteria.mostrarPedidos();
                    break;
                case 0:
                    System.out.println("Cerrando...");
                    break;
                default:
                    System.out.println("Error: numero ingresado inválido.");
                    break;
            }
        } while (opcion != 0);
    }
}
