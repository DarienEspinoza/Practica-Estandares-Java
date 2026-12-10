package com.tienda.app;

import com.tienda.model.Producto;
import java.util.ArrayList;

/**
 * Clase principal de la aplicación de administración de productos de la tienda.
 */
public class TiendaApp {

  /**
   * Punto de entrada de la aplicación. Crea tres productos, los almacena en un
   * {@link ArrayList} y muestra su información en consola.
   *
   * @param args argumentos de línea de comandos (no utilizados)
   */
  public static void main(String[] args) {
    ArrayList<Producto> productos = new ArrayList<>();

    productos.add(new Producto("P001", "Laptop", 15000.00, 10));
    productos.add(new Producto("P002", "Mouse", 350.00, 25));
    productos.add(new Producto("P003", "Teclado", 850.00, 15));

    for (Producto producto : productos) {
      producto.mostrarInformacion();
    }
  }
}
