import React, { useState, useEffect } from 'react';
import { FaCar, FaMotorcycle, FaTruck, FaRefresh, FaEye, FaCalculator, FaTrash, FaPlus, FaEdit } from 'react-icons/fa';
import './App.css';
import Header from './components/Header';
import VehiculoGrid from './components/VehiculoGrid';
import FormularioVehiculo from './components/FormularioVehiculo';
import CotizadorModal from './components/CotizadorModal';
import DetalleModal from './components/DetalleModal';
import { useVehiculos } from './hooks/useVehiculos';

function App() {
  const { vehiculos, loading, error, agregarVehiculo, actualizarVehiculo, eliminarVehiculo, refrescar } = useVehiculos();
  
  const [mostrarFormulario, setMostrarFormulario] = useState(false);
  const [tipoFormulario, setTipoFormulario] = useState(null);
  const [vehiculoEditando, setVehiculoEditando] = useState(null);
  
  const [mostrarCotizador, setMostrarCotizador] = useState(false);
  const [vehiculoCotizar, setVehiculoCotizar] = useState(null);
  
  const [mostrarDetalle, setMostrarDetalle] = useState(false);
  const [vehiculoDetalle, setVehiculoDetalle] = useState(null);

  const handleNuevoVehiculo = (tipo) => {
    setTipoFormulario(tipo);
    setVehiculoEditando(null);
    setMostrarFormulario(true);
  };

  const handleEditar = (vehiculo) => {
    setVehiculoEditando(vehiculo);
    setTipoFormulario(vehiculo.tipoVehiculo);
    setMostrarFormulario(true);
  };

  const handleGuardar = async (datos) => {
    if (vehiculoEditando) {
      await actualizarVehiculo(vehiculoEditando.id, datos);
    } else {
      await agregarVehiculo(datos);
    }
    setMostrarFormulario(false);
    setVehiculoEditando(null);
  };

  const handleEliminar = async (id) => {
    if (window.confirm('¿Está seguro que desea eliminar este vehículo?')) {
      await eliminarVehiculo(id);
    }
  };

  const handleCotizar = (vehiculo) => {
    setVehiculoCotizar(vehiculo);
    setMostrarCotizador(true);
  };

  const handleVerDetalle = (vehiculo) => {
    setVehiculoDetalle(vehiculo);
    setMostrarDetalle(true);
  };

  return (
    <div className="app">
      <Header />
      
      <main className="main-container">
        <section className="action-bar">
          <button className="btn btn-primary btn-auto" onClick={() => handleNuevoVehiculo('AutoMovil')}>
            <FaCar /> Agregar AutoMóvil
          </button>
          <button className="btn btn-primary btn-moto" onClick={() => handleNuevoVehiculo('Motocicleta')}>
            <FaMotorcycle /> Agregar Motocicleta
          </button>
          <button className="btn btn-primary btn-camion" onClick={() => handleNuevoVehiculo('CamionCarga')}>
            <FaTruck /> Agregar Camión
          </button>
          <button className="btn btn-secondary" onClick={refrescar} disabled={loading}>
            <FaRefresh /> Actualizar
          </button>
        </section>

        {error && <div className="error-message">{error}</div>}
        
        <VehiculoGrid 
          vehiculos={vehiculos}
          loading={loading}
          onVer={handleVerDetalle}
          onCotizar={handleCotizar}
          onEditar={handleEditar}
          onEliminar={handleEliminar}
        />
      </main>

      {mostrarFormulario && (
        <FormularioVehiculo
          tipo={tipoFormulario}
          vehiculo={vehiculoEditando}
          onGuardar={handleGuardar}
          onCancelar={() => {
            setMostrarFormulario(false);
            setVehiculoEditando(null);
          }}
        />
      )}

      {mostrarCotizador && (
        <CotizadorModal
          vehiculo={vehiculoCotizar}
          onCerrar={() => {
            setMostrarCotizador(false);
            setVehiculoCotizar(null);
          }}
        />
      )}

      {mostrarDetalle && (
        <DetalleModal
          vehiculo={vehiculoDetalle}
          onCerrar={() => {
            setMostrarDetalle(false);
            setVehiculoDetalle(null);
          }}
        />
      )}
    </div>
  );
}

export default App;
