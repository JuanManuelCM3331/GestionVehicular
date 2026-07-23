import React, { useState } from 'react';
import { FaTimes } from 'react-icons/fa';
import api from '../services/api';
import './CotizadorModal.css';

const CotizadorModal = ({ vehiculo, onCerrar }) => {
  const [dias, setDias] = useState(1);
  const [descuentoPorcentaje, setDescuentoPorcentaje] = useState(0);
  const [cotizacion, setCotizacion] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const calcularCotizacion = async () => {
    setLoading(true);
    setError(null);
    try {
      let response;
      if (descuentoPorcentaje > 0) {
        response = await api.get(`/api/vehiculos/${vehiculo.id}/cotizar-descuento`, {
          params: { dias, descuento: descuentoPorcentaje / 100 }
        });
      } else {
        response = await api.get(`/api/vehiculos/${vehiculo.id}/cotizar`, {
          params: { dias }
        });
      }
      setCotizacion(response.data);
    } catch (err) {
      setError('Error al calcular cotización: ' + (err.message || 'Error desconocido'));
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

  const tarifaDiaria = vehiculo.tarifaDiaria || 50000;
  const subtotal = tarifaDiaria * dias;
  const montoDescuento = descuentoPorcentaje > 0 ? (subtotal * descuentoPorcentaje) / 100 : 0;
  const totalEstimado = subtotal - montoDescuento;

  return (
    <div className="modal">
      <div className="modal-content cotizador-modal">
        <div className="modal-header">
          <h2>💰 Cotizador de Alquiler</h2>
          <button className="modal-close" onClick={onCerrar}>
            <FaTimes />
          </button>
        </div>

        <div className="cotizador-info">
          <div className="info-veiculo">
            <h3>{vehiculo.marca} {vehiculo.modelo}</h3>
            <p className="placa">{vehiculo.placa}</p>
            <p className="propietario">Propietario: {vehiculo.propietario}</p>
          </div>

          <div className="info-tarifa">
            <span className="label">Tarifa Diaria:</span>
            <span className="valor">{formatearPesos(tarifaDiaria)}</span>
          </div>
        </div>

        {error && <div className="error-message">{error}</div>}

        <div className="cotizador-form">
          <div className="form-row">
            <div className="form-group">
              <label htmlFor="dias">Días de Alquiler *</label>
              <input
                type="number"
                id="dias"
                value={dias}
                onChange={(e) => setDias(Math.max(1, parseInt(e.target.value) || 1))}
                min="1"
                max="365"
              />
            </div>

            <div className="form-group">
              <label htmlFor="descuento">Descuento (%) *</label>
              <input
                type="number"
                id="descuento"
                value={descuentoPorcentaje}
                onChange={(e) => setDescuentoPorcentaje(Math.max(0, Math.min(100, parseFloat(e.target.value) || 0)))}
                min="0"
                max="100"
                step="0.1"
              />
            </div>
          </div>

          <button 
            className="btn btn-primary" 
            onClick={calcularCotizacion}
            disabled={loading}
            style={{ width: '100%', marginTop: '16px' }}
          >
            {loading ? 'Calculando...' : 'Calcular Cotización'}
          </button>
        </div>

        {/* Resumen de cotización */}
        <div className="cotizador-resumen">
          <div className="resumen-item">
            <span>Tarifa diaria:</span>
            <strong>{formatearPesos(tarifaDiaria)}</strong>
          </div>
          <div className="resumen-item">
            <span>Número de días:</span>
            <strong>{dias}</strong>
          </div>
          <div className="resumen-item">
            <span>Subtotal:</span>
            <strong>{formatearPesos(subtotal)}</strong>
          </div>
          
          {montoDescuento > 0 && (
            <>
              <div className="resumen-item descuento">
                <span>Descuento ({descuentoPorcentaje}%):</span>
                <strong>-{formatearPesos(montoDescuento)}</strong>
              </div>
              <hr />
            </>
          )}
          
          <div className="resumen-item total">
            <span>Total a Pagar:</span>
            <strong>{formatearPesos(cotizacion?.total || totalEstimado)}</strong>
          </div>
        </div>

        {cotizacion && (
          <div className="cotizacion-resultado">
            <div className="resultado-detalle">
              <h4>Resultado de Cotización</h4>
              <p>Total estimado: <strong>{formatearPesos(cotizacion.total)}</strong></p>
              {cotizacion.conDescuento && (
                <p className="descuento-aplicado">
                  ✓ Descuento del {(cotizacion.porcentajeDescuento * 100).toFixed(1)}% aplicado
                </p>
              )}
            </div>
          </div>
        )}

        <div className="modal-footer">
          <button className="btn btn-secondary" onClick={onCerrar}>
            Cerrar
          </button>
        </div>
      </div>
    </div>
  );
};

export default CotizadorModal;
