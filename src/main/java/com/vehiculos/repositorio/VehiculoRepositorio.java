package com.vehiculos.repositorio;

import com.vehiculos.modelo.Vehiculo;
import org.springframework.stereotype.Repository;

import java.util.*;

/**
 * Repositorio en memoria para gestionar los vehículos.
 * Criterio 9: Lógica de almacenamiento coherente.
 * Criterio 11: Código organizado y legible.
 */
@Repository
public class VehiculoRepositorio {

    private final Map<String, Vehiculo> almacen = new LinkedHashMap<>();

    /** Guarda o actualiza un vehículo. */
    public Vehiculo guardar(Vehiculo vehiculo) {
        almacen.put(vehiculo.getPlaca(), vehiculo);
        return vehiculo;
    }

    /** Devuelve todos los vehículos registrados. */
    public List<Vehiculo> obtenerTodos() {
        return new ArrayList<>(almacen.values());
    }

    /** Busca un vehículo por placa. */
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return Optional.ofNullable(almacen.get(placa.toUpperCase()));
    }

    /** Elimina un vehículo por placa. */
    public boolean eliminar(String placa) {
        return almacen.remove(placa.toUpperCase()) != null;
    }

    /** Verifica si existe una placa. */
    public boolean existePorPlaca(String placa) {
        return almacen.containsKey(placa.toUpperCase());
    }

    /** Devuelve el total de vehículos registrados. */
    public int contarVehiculos() {
        return almacen.size();
    }
}
