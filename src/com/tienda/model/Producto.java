package com.tienda.model;

import com.tienda.util.Validador;
import java.util.Locale;

/**
 * Representa un producto administrado por la tienda.
 */
public class Producto {

  private String codigo;
  private String nombre;
  private double precio;
  private int existencia;

  /**
   * Crea una nueva instancia de {@code Producto} con todos sus atributos.
   *
   * @param codigo identificador único del producto
   * @param nombre nombre descriptivo del producto
   * @param precio precio unitario del producto (debe ser positivo)
   * @param existencia cantidad disponible en inventario (debe ser positiva)
   * @throws IllegalArgumentException si algún parámetro incumple las validaciones
   */
  public Producto(String codigo, String nombre, double precio, int existencia) {
    setCodigo(codigo);
    setNombre(nombre);
    setPrecio(precio);
    setExistencia(existencia);
  }

  /**
   * Obtiene el código del producto.
   *
   * @return código del producto
   */
  public String getCodigo() {
    return codigo;
  }

  /**
   * Establece el código del producto.
   *
   * @param codigo nuevo código del producto
   * @throws IllegalArgumentException si el código es nulo o vacío
   */
  public void setCodigo(String codigo) {
    Validador.validarTextoNoVacio(codigo, "codigo");
    this.codigo = codigo.trim();
  }

  /**
   * Obtiene el nombre del producto.
   *
   * @return nombre del producto
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Establece el nombre del producto.
   *
   * @param nombre nuevo nombre del producto
   * @throws IllegalArgumentException si el nombre es nulo o vacío
   */
  public void setNombre(String nombre) {
    Validador.validarTextoNoVacio(nombre, "nombre");
    this.nombre = nombre.trim();
  }

  /**
   * Obtiene el precio unitario del producto.
   *
   * @return precio del producto
   */
  public double getPrecio() {
    return precio;
  }

  /**
   * Establece el precio unitario del producto.
   *
   * @param precio nuevo precio del producto (debe ser mayor que cero)
   * @throws IllegalArgumentException si el precio no es positivo
   */
  public void setPrecio(double precio) {
    Validador.validarPositivo(precio, "precio");
    this.precio = precio;
  }

  /**
   * Obtiene la cantidad disponible en inventario.
   *
   * @return existencia actual del producto
   */
  public int getExistencia() {
    return existencia;
  }

  /**
   * Establece la cantidad disponible en inventario.
   *
   * @param existencia nueva existencia del producto (debe ser mayor que cero)
   * @throws IllegalArgumentException si la existencia no es positiva
   */
  public void setExistencia(int existencia) {
    Validador.validarPositivo(existencia, "existencia");
    this.existencia = existencia;
  }

  /**
   * Muestra en consola la información formateada del producto.
   */
  public void mostrarInformacion() {
    System.out.println("Código: " + codigo);
    System.out.println("Nombre: " + nombre);
    System.out.println("Precio: $" + String.format(Locale.US, "%.2f", precio));
    System.out.println("Existencia: " + existencia);
  }
}
