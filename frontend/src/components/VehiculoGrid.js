import React from 'react';
import { FaEye, FaCalculator, FaTrash, FaEdit } from 'react-icons/fa';
import './VehiculoGrid.css';

const VehiculoGrid = ({ vehiculos, loading, onVer, onCotizar, onEditar, onEliminar }) => {
  const formatearPesos = (valor) => {
    return new Intl.NumberFormat('es-CO', {
      style: 'currency',
      currency: 'COP',
      minimumFractionDigits: 0,
    }).format(valor);
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
        <span>Cargando vehículos...</span>
      </div>
    );
  }

  if (vehiculos.length === 0) {
    return (
      <div className="empty-state">
        <div style={{ fontSize: '64px', marginBottom: '20px', opacity: 0.3 }}>📋</div>
        <p>No hay vehículos registrados</p>
        <p style={{ fontSize: '12px', opacity: 0.7 }}>Comienza agregando un nuevo vehículo</p>
      </div>
    );
  }

  return (
    <div className="grid-container">
      <div className="grid-header">
        <div>Tipo</div>
        <div>Placa</div>
        <div>Marca</div>
        <div>Modelo</div>
        <div>Año</div>
        <div>Propietario</div>
        <div>Tarifa/Día</div>
        <div>Asegurado</div>
        <div>Acciones</div>
      </div>
      
      {vehiculos.map((vehiculo) => (
        <div key={vehiculo.id} className="grid-row">
          <div className="grid-cell">{vehiculo.tipoVehiculo}</div>
          <div className="grid-cell"><strong>{vehiculo.placa}</strong></div>
          <div className="grid-cell">{vehiculo.marca}</div>
          <div className="grid-cell">{vehiculo.modelo}</div>
          <div className="grid-cell">{vehiculo.anio}</div>
          <div className="grid-cell">{vehiculo.propietario}</div>
          <div className="grid-cell">{formatearPesos(vehiculo.calcularTarifaDiaria ? vehiculo.calcularTarifaDiaria : vehiculo.tarifaDiaria)}</div>
          <div className="grid-cell">{vehiculo.asegurado ? '✅ Sí' : '❌ No'}</div>
          <div className="grid-actions">
            <button className="btn-icon btn-icon-view" onClick={() => onVer(vehiculo)} title="Ver detalle">
              <FaEye />
            </button>
            <button className="btn-icon btn-icon-calc" onClick={() => onCotizar(vehiculo)} title="Cotizar alquiler">
              <FaCalculator />
            </button>
            <button className="btn-icon btn-icon-edit" onClick={() => onEditar(vehiculo)} title="Editar">
              <FaEdit />
            </button>
            <button className="btn-icon btn-icon-delete" onClick={() => onEliminar(vehiculo.id)} title="Eliminar">
              <FaTrash />
            </button>
          </div>
        </div>
      ))}
    </div>
  );
};

export default VehiculoGrid;
