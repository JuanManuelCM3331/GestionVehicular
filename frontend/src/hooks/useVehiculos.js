import { useState, useEffect } from 'react';
import api from '../services/api';

export const useVehiculos = () => {
  const [vehiculos, setVehiculos] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const cargarVehiculos = async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await api.get('/api/vehiculos');
      setVehiculos(response.data);
    } catch (err) {
      setError('Error al cargar los vehículos: ' + (err.message || 'Error desconocido'));
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const agregarVehiculo = async (datos) => {
    setLoading(true);
    setError(null);
    try {
      const response = await api.post('/api/vehiculos', datos);
      setVehiculos([...vehiculos, response.data]);
      return response.data;
    } catch (err) {
      setError('Error al agregar vehículo: ' + (err.message || 'Error desconocido'));
      console.error(err);
      throw err;
    } finally {
      setLoading(false);
    }
  };

  const actualizarVehiculo = async (id, datos) => {
    setLoading(true);
    setError(null);
    try {
      const response = await api.put(`/api/vehiculos/${id}`, datos);
      setVehiculos(vehiculos.map(v => v.id === id ? response.data : v));
      return response.data;
    } catch (err) {
      setError('Error al actualizar vehículo: ' + (err.message || 'Error desconocido'));
      console.error(err);
      throw err;
    } finally {
      setLoading(false);
    }
  };

  const eliminarVehiculo = async (id) => {
    setLoading(true);
    setError(null);
    try {
      await api.delete(`/api/vehiculos/${id}`);
      setVehiculos(vehiculos.filter(v => v.id !== id));
    } catch (err) {
      setError('Error al eliminar vehículo: ' + (err.message || 'Error desconocido'));
      console.error(err);
      throw err;
    } finally {
      setLoading(false);
    }
  };

  const refrescar = async () => {
    await cargarVehiculos();
  };

  useEffect(() => {
    cargarVehiculos();
  }, []);

  return {
    vehiculos,
    loading,
    error,
    agregarVehiculo,
    actualizarVehiculo,
    eliminarVehiculo,
    refrescar
  };
};
