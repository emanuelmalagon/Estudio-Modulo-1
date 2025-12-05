import java.util.Scanner;

public class SistemaGestionProductos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Variables del producto (locales en main)
        String nombre = "N/A";
        double precio = 0.0;
        int cantidad = 0;

        int opcion;

        do {
            System.out.println("\n--- Sistema de Gestión de Productos ---");
            System.out.println("1. Registrar nuevo producto");
            System.out.println("2. Mostrar información del producto actual");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Mostrar resumen completo del producto");
            System.out.println("5. Limpiar datos del producto actual");
            System.out.println("0. Salir");
            System.out.print("Ingrese su opción: ");

            while (!sc.hasNextInt()) {
                System.out.println("Opción inválida, ingrese un número.");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    if (!nombre.equals("N/A")) {
                        System.out.print("Ya existe un producto. ¿Desea sobrescribirlo? (s/n): ");
                        String r = sc.nextLine().trim().toLowerCase();
                        if (!r.equals("s")) {
                            System.out.println("Registro cancelado.");
                            break;
                        }
                    }

                    System.out.print("Ingrese el nombre del producto: ");
                    String nuevoNombre = sc.nextLine();
                    if (nuevoNombre.trim().isEmpty()) {
                        System.out.println("Nombre inválido.");
                        break;
                    }

                    System.out.print("Ingrese el precio unitario: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Precio inválido.");
                        sc.next();
                        break;
                    }
                    double nuevoPrecio = sc.nextDouble();
                    if (nuevoPrecio <= 0) {
                        System.out.println("El precio debe ser mayor a 0.");
                        break;
                    }

                    System.out.print("Ingrese la cantidad en inventario: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Cantidad inválida.");
                        sc.next();
                        break;
                    }
                    int nuevaCantidad = sc.nextInt();
                    sc.nextLine();
                    if (nuevaCantidad < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                        break;
                    }

                    nombre = nuevoNombre;
                    precio = nuevoPrecio;
                    cantidad = nuevaCantidad;
                    System.out.println("Producto registrado exitosamente.");
                    break;

                case 2:
                    if (nombre.equals("N/A")) {
                        System.out.println("No hay datos registrados.");
                    } else {
                        System.out.println("\n--- Información del Producto ---");
                        System.out.println("Nombre: " + nombre);
                        System.out.printf("Precio Unitario: $%.2f\n", precio);
                        System.out.println("Cantidad en Inventario: " + cantidad);
                    }
                    break;

                case 3:
                    if (nombre.equals("N/A")) {
                        System.out.println("No hay datos para calcular inventario.");
                    } else {
                        double valor = precio * cantidad;
                        System.out.printf("Valor total del inventario: $%.2f\n", valor);
                    }
                    break;

                case 4:
                    if (nombre.equals("N/A")) {
                        System.out.println("No hay datos registrados.");
                    } else {
                        System.out.println("\n--- Resumen del Producto ---");
                        System.out.println("Nombre: " + nombre);
                        System.out.printf("Precio Unitario: $%.2f\n", precio);
                        System.out.println("Cantidad en Inventario: " + cantidad);
                        double valor = precio * cantidad;
                        System.out.printf("Valor Total en Inventario: $%.2f\n", valor);

                        String estado = cantidad < 5 ? "Stock bajo" : (cantidad <= 20 ? "Stock suficiente" : "Stock alto");
                        System.out.println("Estado del Stock: " + estado);
                    }
                    break;

                case 5:
                    nombre = "N/A";
                    precio = 0.0;
                    cantidad = 0;
                    System.out.println("Datos borrados exitosamente.");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}