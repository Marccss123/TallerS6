import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainTaller {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Producto> productos = new ArrayList<>();
        BusquedaService busqueda = new BusquedaSecuencialImpl();

        // Carga inicial
        productos.add(new Producto(1, "Laptop", 1200.00));
        productos.add(new Producto(2, "Monitor", 250.00));
        productos.add(new Producto(3, "Teclado", 45.00));

        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Mostrar inventario completo");
            System.out.println("2. Registrar venta mensual");
            System.out.println("3. Actualizar precio de producto");
            System.out.println("4. Buscar producto por ID");
            System.out.println("5. Buscar producto por Nombre");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            // Validación de entrada para evitar que el programa explote si metes letras
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el Enter del buffer
            } else {
                System.out.println("Error: Debe ingresar un numero.");
                scanner.nextLine(); // Limpiar la basura del buffer
                continue; // Vuelve al inicio del bucle
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- INVENTARIO ---");
                    for (Producto p : productos) {
                        System.out.println(p.toString());
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el ID del producto: ");
                    if (scanner.hasNextInt()) {
                        int idVenta = scanner.nextInt();
                        Producto pVenta = busqueda.buscarPorId(productos, idVenta);

                        if (pVenta != null) {
                            System.out.print("Ingrese el mes (1, 2 o 3): ");
                            if (scanner.hasNextInt()) {
                                int mes = scanner.nextInt();
                                if (mes >= 1 && mes <= 3) {
                                    System.out.print("Ingrese monto de venta: $");
                                    if (scanner.hasNextDouble()) {
                                        double monto = scanner.nextDouble();
                                        if (monto >= pVenta.getPrecio()) {
                                            pVenta.setVenta(mes - 1, monto);
                                            System.out.println("Venta registrada con exito.");
                                        } else {
                                            System.out.println("Error: El monto es menor al precio del producto.");
                                        }
                                    } else {
                                        System.out.println("Error: Monto invalido.");
                                        scanner.next();
                                    }
                                } else {
                                    System.out.println("Error: Mes fuera de rango.");
                                }
                            } else {
                                System.out.println("Error: Mes invalido.");
                                scanner.next();
                            }
                        } else {
                            System.out.println("Error: ID no existe.");
                        }
                    } else {
                        System.out.println("Error: ID invalido.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el ID del producto: ");
                    if (scanner.hasNextInt()) {
                        int idPrecio = scanner.nextInt();
                        Producto pPrecio = busqueda.buscarPorId(productos, idPrecio);

                        if (pPrecio != null) {
                            System.out.print("Ingrese el nuevo precio: $");
                            if (scanner.hasNextDouble()) {
                                double nuevoPrecio = scanner.nextDouble();
                                if (nuevoPrecio > 0) {
                                    pPrecio.setPrecio(nuevoPrecio);
                                    System.out.println("Precio actualizado.");
                                } else {
                                    System.out.println("Error: El precio no puede ser 0 o negativo.");
                                }
                            } else {
                                System.out.println("Error: Precio invalido.");
                                scanner.next();
                            }
                        } else {
                            System.out.println("Error: Producto no encontrado.");
                        }
                    } else {
                        System.out.println("Error: ID invalido.");
                        scanner.next();
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID a buscar: ");
                    if (scanner.hasNextInt()) {
                        int idB = scanner.nextInt();
                        Producto pId = busqueda.buscarPorId(productos, idB);
                        if (pId != null) {
                            System.out.println("Encontrado: " + pId.toString());
                        } else {
                            System.out.println("Error: Producto no encontrado.");
                        }
                    } else {
                        System.out.println("Error: ID invalido.");
                        scanner.next();
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String nombre = scanner.nextLine();
                    Producto pNom = busqueda.buscarPorNombre(productos, nombre);
                    if (pNom != null) {
                        System.out.println("Encontrado: " + pNom.toString());
                    } else {
                        System.out.println("Error: Producto no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Error: Opcion fuera de rango (1-6).");
                    break;
            }
        }
        scanner.close();
    }
}