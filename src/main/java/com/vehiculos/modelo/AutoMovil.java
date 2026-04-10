package com.vehiculos.modelo;

/**
 * Subclase que representa un automóvil de pasajeros.
 * Criterio 2: Herencia — extiende Vehiculo con `extends`.
 * Criterio 4: Implementa la interfaz Asegurable a través de Vehiculo.
 */
public class AutoMovil extends Vehiculo {

    // ─── Atributos propios del automóvil (Criterio 10) ──────────────────────
    private int numeroPuertas;
    private String tipoCombustible;
    private boolean tieneAireAcondicionado;

    // ─── Constructores con sobrecarga (Criterio 6) ──────────────────────────

    /**
     * Constructor básico de AutoMovil.
     */
    public AutoMovil(String placa, String marca, String modelo, int anio, int numeroPuertas) {
        super(placa, marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = "Gasolina";
        this.tieneAireAcondicionado = false;
    }

    /**
     * Constructor completo de AutoMovil.
     * Criterio 6: Sobrecarga — misma clase, diferente número de parámetros.
     */
    public AutoMovil(String placa, String marca, String modelo, int anio,
                     double precioBase, String propietario,
                     int numeroPuertas, String tipoCombustible, boolean tieneAireAcondicionado) {
        super(placa, marca, modelo, anio, precioBase, propietario);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    // ─── Implementación de métodos abstractos (Criterio 7) ──────────────────

    /**
     * Calcula la tarifa diaria de alquiler según características del auto.
     * Criterio 2 y 9: Polimorfismo y lógica de negocio coherente.
     */
    @Override
    public double calcularTarifaDiaria() {
        double tarifa = getPrecioBase() > 0 ? getPrecioBase() * 0.002 : 80_000;
        if (tieneAireAcondicionado) tarifa += 15_000;
        if (numeroPuertas >= 5) tarifa += 10_000;
        return tarifa;
    }

    @Override
    public String getTipoVehiculo() {
        return "AutoMovil";
    }

    // ─── Implementación de Asegurable (Criterio 4) ──────────────────────────

    /**
     * Calcula el seguro mensual del automóvil.
     * Criterio 4: Implementa método declarado en la interfaz Asegurable.
     */
    @Override
    public double calcularCostoSeguro() {
        double base = getPrecioBase() > 0 ? getPrecioBase() * 0.005 : 120_000;
        return tieneAireAcondicionado ? base * 1.1 : base;
    }

    @Override
    public String getTipoCobertura() {
        return tieneAireAcondicionado
                ? "Cobertura Total (con extras)"
                : "Cobertura Básica";
    }

    // ─── Métodos propios del AutoMovil (Criterio 5 — sobrecarga) ────────────

    /**
     * Verifica si el automóvil es apto para una cantidad de pasajeros.
     * Criterio 5: Sobrecarga de método propio — versión sin tolerancia.
     */
    public boolean esAptoParaPasajeros(int cantidadPasajeros) {
        int capacidad = numeroPuertas >= 5 ? 7 : 5;
        return cantidadPasajeros <= capacidad;
    }

    /**
     * Verifica si el automóvil es apto con equipaje adicional.
     * Criterio 5: Sobrecarga — versión con consideración de equipaje.
     */
    public boolean esAptoParaPasajeros(int cantidadPasajeros, boolean conEquipajeExtra) {
        int capacidad = numeroPuertas >= 5 ? 7 : 5;
        if (conEquipajeExtra) capacidad -= 1;
        return cantidadPasajeros <= capacidad;
    }

    // ─── Getters y Setters (Criterio 10) ────────────────────────────────────

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    public String getTipoCombustible() { return tipoCombustible; }
    public void setTipoCombustible(String tipoCombustible) { this.tipoCombustible = tipoCombustible; }

    public boolean isTieneAireAcondicionado() { return tieneAireAcondicionado; }
    public void setTieneAireAcondicionado(boolean tieneAireAcondicionado) {
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }
}
