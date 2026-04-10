package com.vehiculos.modelo;

/**
 * Subclase que representa un camión de carga.
 * Criterio 2: Herencia — tercera subclase que extiende Vehiculo.
 */
public class CamionCarga extends Vehiculo {

    // ─── Atributos propios (Criterio 10) ────────────────────────────────────
    private double capacidadToneladasMaxima;
    private int numeroEjes;
    private boolean tieneRefrigeracion;

    // ─── Constructores con sobrecarga (Criterio 6) ──────────────────────────

    /**
     * Constructor básico de CamionCarga.
     */
    public CamionCarga(String placa, String marca, String modelo, int anio,
                       double capacidadToneladasMaxima) {
        super(placa, marca, modelo, anio);
        this.capacidadToneladasMaxima = capacidadToneladasMaxima;
        this.numeroEjes = 2;
        this.tieneRefrigeracion = false;
    }

    /**
     * Constructor completo de CamionCarga.
     * Criterio 6: Sobrecarga de constructor.
     */
    public CamionCarga(String placa, String marca, String modelo, int anio,
                       double precioBase, String propietario,
                       double capacidadToneladasMaxima, int numeroEjes,
                       boolean tieneRefrigeracion) {
        super(placa, marca, modelo, anio, precioBase, propietario);
        this.capacidadToneladasMaxima = capacidadToneladasMaxima;
        this.numeroEjes = numeroEjes;
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // ─── Implementación de métodos abstractos ───────────────────────────────

    /**
     * Tarifa basada en capacidad y extras del camión.
     */
    @Override
    public double calcularTarifaDiaria() {
        double tarifa = getPrecioBase() > 0 ? getPrecioBase() * 0.0025 : 150_000;
        tarifa += capacidadToneladasMaxima * 8_000;
        if (tieneRefrigeracion) tarifa += 50_000;
        if (numeroEjes > 3) tarifa += 30_000;
        return tarifa;
    }

    @Override
    public String getTipoVehiculo() {
        return "CamionCarga";
    }

    // ─── Implementación de Asegurable (Criterio 4) ──────────────────────────

    @Override
    public double calcularCostoSeguro() {
        double base = getPrecioBase() > 0 ? getPrecioBase() * 0.008 : 350_000;
        if (tieneRefrigeracion) base *= 1.25;
        return base;
    }

    @Override
    public String getTipoCobertura() {
        return tieneRefrigeracion
                ? "Cobertura Industrial con Refrigeración"
                : "Cobertura Industrial Estándar";
    }

    // ─── Métodos propios con sobrecarga (Criterio 5) ────────────────────────

    /**
     * Verifica si el camión puede transportar determinada carga.
     * Criterio 5: Sobrecarga — versión sin margen de seguridad.
     */
    public boolean puedeTransportarCarga(double toneladasCarga) {
        return toneladasCarga <= capacidadToneladasMaxima;
    }

    /**
     * Verifica si el camión puede transportar la carga con margen de seguridad.
     * Criterio 5: Sobrecarga — versión con porcentaje de margen.
     */
    public boolean puedeTransportarCarga(double toneladasCarga, double margenSeguridadPorcentaje) {
        double capacidadEfectiva = capacidadToneladasMaxima * (1 - margenSeguridadPorcentaje / 100);
        return toneladasCarga <= capacidadEfectiva;
    }

    // ─── Getters y Setters (Criterio 10) ────────────────────────────────────

    public double getCapacidadToneladasMaxima() { return capacidadToneladasMaxima; }
    public void setCapacidadToneladasMaxima(double capacidadToneladasMaxima) {
        this.capacidadToneladasMaxima = capacidadToneladasMaxima;
    }

    public int getNumeroEjes() { return numeroEjes; }
    public void setNumeroEjes(int numeroEjes) { this.numeroEjes = numeroEjes; }

    public boolean isTieneRefrigeracion() { return tieneRefrigeracion; }
    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }
}
