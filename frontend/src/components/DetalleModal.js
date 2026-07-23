import React, { useState, useEffect } from 'react';
import { FaTimes } from 'react-icons/fa';
import api from '../services/api';
import './DetalleModal.css';

const DetalleModal = ({ vehiculo, onCerrar }) => {
  const [seguro, setSeguro] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    cargarSeguro();
  }, [vehiculo]);

  const cargarSeguro = async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await api.get(`/api/vehiculos/${vehiculo.id}/seguro`);
      setSeguro(response.data);
    } catch (err) {
      setError('Error al cargar información de seguro');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const formatearPesos = (valor) => {
    return new Intl.NumberFormat('es-CO', {
      style: 'currency',
      currency: 'COP',
      minimumFractionDigits: 0,
    }).format(valor);
  };

  return (
    <div className="modal">
      <div className="modal-content detalle-modal">
        <div className="modal-header">
          <h2>🔍 Detalle del Vehículo</h2>
          <button className="modal-close" onClick={onCerrar}>
            <FaTimes />
          </button>
        </div>

        <div className="detalle-contenido">
          {/* Información básica */}
          <div className="detalle-seccion">
            <h3>Información General</h3>
            <div className="detalle-grid">
              <div className="detalle-item">
                <span className="label">Tipo:</span>
                <span className="valor">{vehiculo.tipoVehiculo}</span>
              </div>
              <div className="detalle-item">
                <span className="label">Placa:</span>
                <span className="valor placa">{vehiculo.placa}</span>
              </div>
              <div className="detalle-item">
                <span className="label">Marca:</span>
                <span className="valor">{vehiculo.marca}</span>
              </div>
              <div className="detalle-item">
                <span className="label">Modelo:</span>
                <span className="valor">{vehiculo.modelo}</span>
              </div>
              <div className="detalle-item">
                <span className="label">Año:</span>
                <span className="valor">{vehiculo.anio}</span>
              </div>
              <div className="detalle-item">
                <span className="label">Propietario:</span>
                <span className="valor">{vehiculo.propietario}</span>
              </div>
            </div>
          </div>

          {/* Información financiera */}
          <div className="detalle-seccion">
            <h3>Información Financiera</h3>
            <div className="detalle-grid">
              <div className="detalle-item full-width">
                <span className="label">Tarifa Diaria:</span>
                <span className="valor tarifa">{formatearPesos(vehiculo.tarifaDiaria || 50000)}</span>
              </div>
            </div>
          </div>

          {/* Información de seguro */}
          <div className="detalle-seccion">
            <h3>Información de Seguro</h3>
            {loading ? (
              <div className="loading-small">Cargando información...</div>
            ) : error ? (
              <div className="error-message">{error}</div>
            ) : seguro ? (
              <div className="detalle-grid">
                <div className="detalle-item full-width">
                  <span className="label">Estado:</span>
                  <span className="valor">
                    {seguro.asegurado ? (
                      <span className="estado-asegurado">✅ Asegurado</span>
                    ) : (
                      <span className="estado-no-asegurado">❌ Sin asegurar</span>
                    )}
                  </span>
                </div>
                {seguro.costo > 0 && (
                  <div className="detalle-item full-width">
                    <span className="label">Costo de Seguro:</span>
                    <span className="valor seguro">{formatearPesos(seguro.costo)}</span>
                  </div>
                )}
              </div>
            ) : null}
          </div>

          {/* Estado actual */}
          <div className="detalle-seccion">
            <h3>Estado</h3>
            <div className="estado-badges">
              <div className={`badge ${vehiculo.asegurado ? 'badge-success' : 'badge-warning'}`}>
                {vehiculo.asegurado ? '✓ Asegurado' : '⚠ Sin asegurar'}
              </div>
            </div>
          </div>
        </div>

        <div className="modal-footer">
          <button className="btn btn-secondary" onClick={onCerrar}>
            Cerrar
          </button>
        </div>
      </div>
    </div>
  );
};

export default DetalleModal;
