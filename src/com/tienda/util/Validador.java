package com.tienda.util;

/**
 * Utilidades de validación para los datos de productos de la tienda.
 */
public final class Validador {

  private Validador() {
    // Evita la instanciación de la clase utilitaria.
  }

  /**
   * Valida que una cadena de texto no sea nula ni esté vacía.
   *
   * @param valor texto a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el texto es nulo o solo contiene espacios
   */
  public static void validarTextoNoVacio(String valor, String nombreCampo) {
    if (valor == null || valor.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' no puede estar vacío.");
    }
  }

  /**
   * Valida que un valor numérico decimal sea estrictamente positivo.
   *
   * @param valor número a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el valor es menor o igual a cero
   */
  public static void validarPositivo(double valor, String nombreCampo) {
    if (valor <= 0) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' debe ser mayor que cero.");
    }
  }

  /**
   * Valida que un valor entero sea estrictamente positivo.
   *
   * @param valor número entero a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el valor es menor o igual a cero
   */
  public static void validarPositivo(int valor, String nombreCampo) {
    if (valor <= 0) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' debe ser mayor que cero.");
    }
  }
}
