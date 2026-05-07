package main;

import dao.ProductoDao;
import java.math.BigDecimal;
import java.util.Scanner;
import modelo.Productos;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductoDao dao = new ProductoDao();

        int opcion;

        do {

            System.out.println("\n=========== TIENDA ===========");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.println("==============================");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // AGREGAR
                case 1:

                    Productos nuevo = new Productos();

                    System.out.print("Nombre: ");
                    nuevo.setNombre(sc.nextLine());

                    System.out.print("Precio: ");
                    nuevo.setPrecio(new BigDecimal(sc.nextLine()));

                    dao.agregar(nuevo);

                    break;

                // LISTAR
                case 2:

                    System.out.println("\n===== LISTA PRODUCTOS =====");

                    for (Productos p : dao.listar()) {

                        System.out.println(
                                p.getId() + " - "
                                + p.getNombre() + " - S/ "
                                + p.getPrecio()
                        );
                    }

                    break;

                // ACTUALIZAR
                case 3:

                    Productos actualizar = new Productos();

                    System.out.print("ID del producto: ");
                    actualizar.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    actualizar.setNombre(sc.nextLine());

                    System.out.print("Nuevo precio: ");
                    actualizar.setPrecio(new BigDecimal(sc.nextLine()));

                    dao.actualizar(actualizar);

                    break;

                // ELIMINAR
                case 4:

                    System.out.print("ID del producto a eliminar: ");
                    int idEliminar = sc.nextInt();

                    dao.eliminar(idEliminar);

                    break;

                // SALIR
                case 5:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}