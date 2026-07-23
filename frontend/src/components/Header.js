import React from 'react';
import { FaCar } from 'react-icons/fa';
import './Header.css';

const Header = () => {
  return (
    <header className="header">
      <div className="header-content">
        <div className="header-left">
          <div className="header-icon">
            <FaCar />
          </div>
          <div className="header-text">
            <h1 className="header-title">🚗 Gestión Vehicular</h1>
            <p className="header-subtitle">Sistema de administración de vehículos con React y Spring Boot</p>
          </div>
        </div>
      </div>
    </header>
  );
};

export default Header;
