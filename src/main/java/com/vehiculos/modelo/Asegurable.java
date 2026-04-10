package com.vehiculos.modelo;

/**
 * Interfaz que define el contrato de aseguramiento para vehículos.
 * Criterio 3: Declaración de interfaz en el proyecto.
 */
public interface Asegurable {

    /**
     * Calcula el costo del seguro del vehículo.
     * @return costo del seguro en pesos colombianos
     */
    double calcularCostoSeguro();

    /**
     * Calcula el costo del seguro para un período determinado.
     * Criterio 5: Sobrecarga de métodos en interfaz.
     * @param meses número de meses a asegurar
     * @return costo del seguro para el período indicado
     */
    double calcularCostoSeguro(int meses);

    /**
     * Verifica si el vehículo está actualmente asegurado.
     * @return true si tiene seguro vigente, false en caso contrario
     */
    boolean estaAsegurado();

    /**
     * Obtiene el tipo de cobertura del seguro.
     * @return descripción del tipo de cobertura
     */
    String getTipoCobertura();
}
