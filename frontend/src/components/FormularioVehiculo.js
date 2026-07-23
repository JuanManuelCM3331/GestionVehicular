import React, { useState, useEffect } from 'react';
import { FaTimes } from 'react-icons/fa';
import './FormularioVehiculo.css';

const FormularioVehiculo = ({ tipo, vehiculo, onGuardar, onCancelar }) => {
  const [formData, setFormData] = useState({
    tipoVehiculo: tipo,
    placa: '',
    marca: '',
    modelo: '',
    anio: new Date().getFullYear(),
    propietario: '',
    tarifaDiaria: 50000,
    asegurado: false,
    ...vehiculo
  });

  useEffect(() => {
    if (vehiculo) {
      setFormData(vehiculo);
    }
  }, [vehiculo]);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setFormData({
      ...formData,
      [name]: type === 'checkbox' ? checked : type === 'number' ? Number(value) : value
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onGuardar(formData);
  };

  const getTipoLabel = () => {
    switch (tipo) {
      case 'AutoMovil':
        return 'Automóvil';
      case 'Motocicleta':
        return 'Motocicleta';
      case 'CamionCarga':
        return 'Camión de Carga';
      default:
        return 'Vehículo';
    }
  };

  const currentYear = new Date().getFullYear();

  return (
    <div className="modal">
      <div className="modal-content">
        <div className="modal-header">
          <h2>{vehiculo ? 'Editar' : 'Agregar nuevo'} {getTipoLabel()}</h2>
          <button className="modal-close" onClick={onCancelar}>
            <FaTimes />
          </button>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="placa">Placa *</label>
            <input
              type="text"
              id="placa"
              name="placa"
              value={formData.placa}
              onChange={handleChange}
              required
              placeholder="Ej: ABC-123"
              maxLength="20"
            />
          </div>

          <div className="form-row">
            <div className="form-group">
              <label htmlFor="marca">Marca *</label>
              <input
                type="text"
                id="marca"
                name="marca"
                value={formData.marca}
                onChange={handleChange}
                required
                placeholder="Ej: Toyota"
              />
            </div>

            <div className="form-group">
              <label htmlFor="modelo">Modelo *</label>
              <input
                type="text"
                id="modelo"
                name="modelo"
                value={formData.modelo}
                onChange={handleChange}
                required
                placeholder="Ej: Corolla"
              />
            </div>
          </div>

          <div className="form-row">
            <div className="form-group">
              <label htmlFor="anio">Año *</label>
              <input
                type="number"
                id="anio"
                name="anio"
                value={formData.anio}
                onChange={handleChange}
                required
                min="1900"
                max={currentYear}
              />
            </div>

            <div className="form-group">
              <label htmlFor="propietario">Propietario *</label>
              <input
                type="text"
                id="propietario"
                name="propietario"
                value={formData.propietario}
                onChange={handleChange}
                required
                placeholder="Nombre del propietario"
              />
            </div>
          </div>

          <div className="form-row">
            <div className="form-group">
              <label htmlFor="tarifaDiaria">Tarifa Diaria (COP) *</label>
              <input
                type="number"
                id="tarifaDiaria"
                name="tarifaDiaria"
                value={formData.tarifaDiaria}
                onChange={handleChange}
                required
                min="0"
                step="1000"
              />
            </div>

            <div className="form-group checkbox-group">
              <label>
                <input
                  type="checkbox"
                  name="asegurado"
                  checked={formData.asegurado}
                  onChange={handleChange}
                />
                <span>Asegurado</span>
              </label>
            </div>
          </div>

          <div className="modal-footer">
            <button type="button" className="btn btn-secondary" onClick={onCancelar}>
              Cancelar
            </button>
            <button type="submit" className="btn btn-success">
              {vehiculo ? 'Actualizar' : 'Guardar'} Vehículo
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default FormularioVehiculo;
