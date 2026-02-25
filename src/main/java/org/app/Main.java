package org.app;

import org.app.services.Logica;
import org.app.dto.ProductoDTO;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Logica logica = Logica.getInstance();
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = obtenerOpcion();

            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> obtenerProductos();
                case 3 -> actualizarProducto();
                case 4 -> eliminarProducto();
                case 5 -> continuar = false;
                default -> System.out.println("Opción no válida");
            }
        }
        System.out.println("¡Hasta luego!");

    }
    private static void mostrarMenu() {
        System.out.println("\n=== Gestión de Productos ===");
        System.out.println("1. Crear producto");
        System.out.println("2. Mostrar producto");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int obtenerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void crearProducto() {
        System.out.println("\n=== Crear Producto ===");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Stock: ");
        int stock = Integer.parseInt(scanner.nextLine());

        ProductoDTO productoDTO = new ProductoDTO();
        productoDTO.setNombre(nombre);
        productoDTO.setStock(stock);

        try {
            productoDTO = logica.crearProducto(productoDTO);
            System.out.println("Producto creado exitosamente con ID: " + productoDTO.getId());
        } catch (Exception e) {
            System.out.println("Error al crear el producto: " + e.getMessage());
        }
    }

    private static void obtenerProductos() {
        System.out.println("\n=== Lista de Prodctos ===");
        List<ProductoDTO> productos = logica.obtenerProductos();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (ProductoDTO producto : productos) {
            System.out.println("\nID: " + producto.getId());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Stock: " + producto.getStock());
            System.out.println("Es Activo: " + producto.isEsActivo());
        }
    }

    private static void actualizarProducto() {
        System.out.println("\n=== Actualizar Producto ===");

        System.out.print("ID del producto a actualizar: ");
        int id = Integer.parseInt(scanner.nextLine());
        ProductoDTO productoDTO = logica.obtenerProducto(id);
        if (productoDTO == null) {
            System.out.println("producto no encontrado.");
            return;
        }

        System.out.print("Nuevo Nombre (actual: " + productoDTO.getNombre() + "): ");
        String nombre = scanner.nextLine();
        if (!nombre.isEmpty()) {
            productoDTO.setNombre(nombre);
        }

        System.out.print("Nuevo stock (actual: " + productoDTO.getStock() + "): ");
        int stock = Integer.parseInt(scanner.nextLine());
        productoDTO.setStock(stock);


        System.out.print("Nuevo estado (actual: " + productoDTO.isEsActivo() + "): ");
        boolean esActivo = Boolean.parseBoolean(scanner.nextLine());
        try {
            productoDTO = logica.actualizarProducto(productoDTO, id);
            System.out.println("Producto actualizado exitosamente.");
        } catch (Exception e) {
            System.out.println("Error al actualizar el producto: " + e.getMessage());
        }
    }

    private static void eliminarProducto() {
        System.out.println("\n=== Eliminar Producto ===");

        System.out.print("ID del producto a eliminar: ");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            logica.eliminarProducto(id);
            System.out.println("Producto eliminado exitosamente.");
        } catch (Exception e) {
            System.out.println("Error al eliminar el producto: " + e.getMessage());
        }
    }

}
