package com.vehiculos.modelo;

/**
 * Subclase que representa una motocicleta.
 * Criterio 2: Herencia — extiende Vehiculo.
 * Criterio 4: Implementa Asegurable a través de Vehiculo.
 */
public class Motocicleta extends Vehiculo {

    // ─── Atributos propios (Criterio 10) ────────────────────────────────────
    private int cilindraje;
    private String tipoMoto; // Deportiva, Touring, Scooter, Enduro
    private boolean tieneTopCase;

    // ─── Constructores con sobrecarga (Criterio 6) ──────────────────────────

    /**
     * Constructor básico de Motocicleta.
     */
    public Motocicleta(String placa, String marca, String modelo, int anio, int cilindraje) {
        super(placa, marca, modelo, anio);
        this.cilindraje = cilindraje;
        this.tipoMoto = "Estándar";
        this.tieneTopCase = false;
    }

    /**
     * Constructor completo de Motocicleta.
     * Criterio 6: Sobrecarga de constructor.
     */
    public Motocicleta(String placa, String marca, String modelo, int anio,
                       double precioBase, String propietario,
                       int cilindraje, String tipoMoto, boolean tieneTopCase) {
        super(placa, marca, modelo, anio, precioBase, propietario);
        this.cilindraje = cilindraje;
        this.tipoMoto = tipoMoto;
        this.tieneTopCase = tieneTopCase;
    }

    // ─── Implementación de métodos abstractos ───────────────────────────────

    /**
     * Tarifa basada en cilindraje y tipo de moto.
     * Criterio 9: Lógica de negocio funcional y coherente.
     */
    @Override
    public double calcularTarifaDiaria() {
        double tarifa = getPrecioBase() > 0 ? getPrecioBase() * 0.0015 : 40_000;
        if (cilindraje > 600) tarifa += 20_000;
        else if (cilindraje > 250) tarifa += 10_000;
        if (tieneTopCase) tarifa += 5_000;
        return tarifa;
    }

    @Override
    public String getTipoVehiculo() {
        return "Motocicleta";
    }

    // ─── Implementación de Asegurable (Criterio 4) ──────────────────────────

    @Override
    public double calcularCostoSeguro() {
        double base = getPrecioBase() > 0 ? getPrecioBase() * 0.007 : 80_000;
        // Motos deportivas tienen mayor riesgo
        return tipoMoto.equalsIgnoreCase("Deportiva") ? base * 1.3 : base;
    }

    @Override
    public String getTipoCobertura() {
        return cilindraje > 600 ? "Cobertura Premium" : "Cobertura Estándar";
    }

    // ─── Métodos propios con sobrecarga (Criterio 5) ────────────────────────

    /**
     * Verifica si la moto es apta para una ruta.
     * Criterio 5: Sobrecarga — versión básica sin considerar clima.
     */
    public boolean esAptaParaRuta(String tipoRuta) {
        return switch (tipoRuta.toLowerCase()) {
            case "ciudad" -> true;
            case "carretera" -> cilindraje >= 200;
            case "offroad" -> tipoMoto.equalsIgnoreCase("Enduro");
            default -> false;
        };
    }

    /**
     * Verifica si la moto es apta para una ruta considerando condición climática.
     * Criterio 5: Sobrecarga con parámetro adicional.
     */
    public boolean esAptaParaRuta(String tipoRuta, boolean condicionLluvia) {
        if (condicionLluvia && tipoMoto.equalsIgnoreCase("Deportiva")) return false;
        return esAptaParaRuta(tipoRuta);
    }

    // ─── Getters y Setters (Criterio 10) ────────────────────────────────────

    public int getCilindraje() { return cilindraje; }
    public void setCilindraje(int cilindraje) { this.cilindraje = cilindraje; }

    public String getTipoMoto() { return tipoMoto; }
    public void setTipoMoto(String tipoMoto) { this.tipoMoto = tipoMoto; }

    public boolean isTieneTopCase() { return tieneTopCase; }
    public void setTieneTopCase(boolean tieneTopCase) { this.tieneTopCase = tieneTopCase; }
}
