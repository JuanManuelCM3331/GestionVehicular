package com.vehiculos.modelo;

/**
 * Clase abstracta que representa un vehículo genérico.
 * Criterio 2: Superclase de la jerarquía de herencia.
 * Criterio 7: Métodos bien definidos con tipos de retorno, nombres descriptivos y parámetros claros.
 * Criterio 10: Encapsulamiento con atributos privados y acceso controlado por getters/setters.
 */
public abstract class Vehiculo implements Asegurable {

    // ─── Atributos encapsulados (Criterio 10) ───────────────────────────────
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double precioBase;
    private boolean asegurado;
    private String propietario;

    // ─── Constructores con sobrecarga (Criterio 6) ──────────────────────────

    /**
     * Constructor mínimo con datos esenciales.
     */
    public Vehiculo(String placa, String marca, String modelo, int anio) {
        validarPlaca(placa);
        this.placa = placa.toUpperCase();
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precioBase = 0.0;
        this.asegurado = false;
        this.propietario = "Sin registrar";
    }

    /**
     * Constructor completo con precio base y propietario.
     * Criterio 6: Sobrecarga de constructores — misma clase, diferente firma.
     */
    public Vehiculo(String placa, String marca, String modelo, int anio,
                    double precioBase, String propietario) {
        validarPlaca(placa);
        validarAnio(anio);
        validarPrecio(precioBase);
        this.placa = placa.toUpperCase();
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precioBase = precioBase;
        this.asegurado = false;
        this.propietario = propietario;
    }

    /**
     * Constructor completo con estado de seguro.
     * Criterio 6: Tercer constructor — firma distinta.
     */
    public Vehiculo(String placa, String marca, String modelo, int anio,
                    double precioBase, String propietario, boolean asegurado) {
        this(placa, marca, modelo, anio, precioBase, propietario);
        this.asegurado = asegurado;
    }

    // ─── Método abstracto (cada subclase lo implementa diferente) ───────────

    /**
     * Calcula la tarifa diaria de alquiler del vehículo.
     * Criterio 2: Polimorfismo — cada subclase define su propia lógica.
     * @return tarifa diaria en pesos colombianos
     */
    public abstract double calcularTarifaDiaria();

    /**
     * Devuelve el tipo de vehículo (automóvil, moto, camión…).
     * @return nombre del tipo de vehículo
     */
    public abstract String getTipoVehiculo();

    // ─── Métodos concretos (Criterio 7) ─────────────────────────────────────

    /**
     * Cotiza el alquiler para un número determinado de días.
     * Criterio 5: Sobrecarga de métodos — versión sin descuento.
     * @param dias cantidad de días de alquiler
     * @return costo total sin descuento
     */
    public double cotizarAlquiler(int dias) {
        if (dias <= 0) throw new IllegalArgumentException("Los días deben ser positivos.");
        return calcularTarifaDiaria() * dias;
    }

    /**
     * Cotiza el alquiler aplicando un porcentaje de descuento.
     * Criterio 5: Sobrecarga de métodos — versión con descuento.
     * @param dias         cantidad de días de alquiler
     * @param descuento    porcentaje de descuento (0-100)
     * @return costo total con descuento aplicado
     */
    public double cotizarAlquiler(int dias, double descuento) {
        if (descuento < 0 || descuento > 100)
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100.");
        double total = cotizarAlquiler(dias);
        return total - (total * descuento / 100);
    }

    /**
     * Cotiza el alquiler con descuento y seguro opcional.
     * Criterio 5: Tercera sobrecarga del mismo método.
     * @param dias              cantidad de días
     * @param descuento         porcentaje de descuento
     * @param incluirSeguro     si se suma el costo del seguro mensual
     * @return costo total con descuento y seguro si aplica
     */
    public double cotizarAlquiler(int dias, double descuento, boolean incluirSeguro) {
        double total = cotizarAlquiler(dias, descuento);
        if (incluirSeguro) {
            double meses = Math.ceil(dias / 30.0);
            total += calcularCostoSeguro((int) meses);
        }
        return total;
    }

    /**
     * Genera un resumen de información del vehículo.
     * @return cadena descriptiva del vehículo
     */
    public String generarResumen() {
        return String.format("[%s] %s %s %s (%d) — Propietario: %s | Tarifa/día: $%.0f | Asegurado: %s",
                getTipoVehiculo(), placa, marca, modelo, anio, propietario,
                calcularTarifaDiaria(), asegurado ? "Sí" : "No");
    }

    // ─── Validaciones privadas (Criterio 10) ────────────────────────────────

    private void validarPlaca(String placa) {
        if (placa == null || placa.isBlank())
            throw new IllegalArgumentException("La placa no puede estar vacía.");
    }

    private void validarAnio(int anio) {
        if (anio < 1900 || anio > 2100)
            throw new IllegalArgumentException("Año inválido: " + anio);
    }

    private void validarPrecio(double precio) {
        if (precio < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo.");
    }

    // ─── Getters y Setters encapsulados (Criterio 10) ───────────────────────

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) {
        validarPlaca(placa);
        this.placa = placa.toUpperCase();
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }

    public void setAnio(int anio) {
        validarAnio(anio);
        this.anio = anio;
    }

    public double getPrecioBase() { return precioBase; }

    public void setPrecioBase(double precioBase) {
        validarPrecio(precioBase);
        this.precioBase = precioBase;
    }

    public boolean isAsegurado() { return asegurado; }
    public void setAsegurado(boolean asegurado) { this.asegurado = asegurado; }

    public String getPropietario() { return propietario; }
    public void setPropietario(String propietario) { this.propietario = propietario; }

    // ─── Implementación base de Asegurable ──────────────────────────────────

    @Override
    public boolean estaAsegurado() { return this.asegurado; }

    @Override
    public double calcularCostoSeguro(int meses) {
        return calcularCostoSeguro() * meses;
    }

    @Override
    public String toString() { return generarResumen(); }
}
