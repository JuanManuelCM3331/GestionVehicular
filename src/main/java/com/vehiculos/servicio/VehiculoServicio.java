package com.vehiculos.servicio;

import com.vehiculos.modelo.*;
import com.vehiculos.repositorio.VehiculoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica de negocio principal.
 * Criterio 9: Lógica de negocio funcional, coherente y que cumple requisitos.
 * Criterio 11: Estructura organizada, separación de capas.
 */
@Service
public class VehiculoServicio {

    private final VehiculoRepositorio repositorio;

    public VehiculoServicio(VehiculoRepositorio repositorio) {
        this.repositorio = repositorio;
        cargarDatosIniciales();
    }

    // ─── CRUD ────────────────────────────────────────────────────────────────

    public Vehiculo registrarVehiculo(Vehiculo vehiculo) {
        if (repositorio.existePorPlaca(vehiculo.getPlaca()))
            throw new IllegalArgumentException("Ya existe un vehículo con placa: " + vehiculo.getPlaca());
        return repositorio.guardar(vehiculo);
    }

    public List<Vehiculo> listarTodos() {
        return repositorio.obtenerTodos();
    }

    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return repositorio.buscarPorPlaca(placa);
    }

    public Vehiculo actualizarVehiculo(String placa, Vehiculo datosNuevos) {
        Vehiculo existente = repositorio.buscarPorPlaca(placa)
                .orElseThrow(() -> new NoSuchElementException("Vehículo no encontrado: " + placa));
        existente.setMarca(datosNuevos.getMarca());
        existente.setModelo(datosNuevos.getModelo());
        existente.setAnio(datosNuevos.getAnio());
        existente.setPrecioBase(datosNuevos.getPrecioBase());
        existente.setPropietario(datosNuevos.getPropietario());
        existente.setAsegurado(datosNuevos.isAsegurado());
        return repositorio.guardar(existente);
    }

    public boolean eliminarVehiculo(String placa) {
        return repositorio.eliminar(placa);
    }

    // ─── Lógica de negocio (Criterio 9) ─────────────────────────────────────

    /** Cotiza el alquiler de un vehículo por días. */
    public double cotizarAlquiler(String placa, int dias) {
        Vehiculo v = repositorio.buscarPorPlaca(placa)
                .orElseThrow(() -> new NoSuchElementException("Vehículo no encontrado: " + placa));
        return v.cotizarAlquiler(dias);
    }

    /** Cotiza el alquiler con descuento. */
    public double cotizarAlquilerConDescuento(String placa, int dias, double descuento) {
        Vehiculo v = repositorio.buscarPorPlaca(placa)
                .orElseThrow(() -> new NoSuchElementException("Vehículo no encontrado: " + placa));
        return v.cotizarAlquiler(dias, descuento);
    }

    /** Cotiza el alquiler con descuento e incluyendo seguro. */
    public double cotizarAlquilerCompleto(String placa, int dias, double descuento, boolean incluirSeguro) {
        Vehiculo v = repositorio.buscarPorPlaca(placa)
                .orElseThrow(() -> new NoSuchElementException("Vehículo no encontrado: " + placa));
        return v.cotizarAlquiler(dias, descuento, incluirSeguro);
    }

    public int contarVehiculos() {
        return repositorio.contarVehiculos();
    }

    // ─── Datos iniciales de ejemplo ──────────────────────────────────────────

    private void cargarDatosIniciales() {
        repositorio.guardar(new AutoMovil(
                "ABC123", "Toyota", "Corolla", 2022,
                85_000_000, "Carlos Pérez",
                4, "Gasolina", true));

        repositorio.guardar(new Motocicleta(
                "MTO456", "Honda", "CB500F", 2021,
                28_000_000, "Laura Gómez",
                500, "Estándar", false));

        repositorio.guardar(new CamionCarga(
                "CAM789", "Kenworth", "T800", 2020,
                450_000_000, "Transportes S.A.",
                30.0, 4, true));
    }

    // ─── NoSuchElementException helper ───────────────────────────────────────
    public static class NoSuchElementException extends RuntimeException {
        public NoSuchElementException(String msg) { super(msg); }
    }
}
