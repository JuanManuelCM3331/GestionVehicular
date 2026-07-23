# Gestión Vehicular - Frontend React

Frontend moderno en React para el sistema de gestión vehicular.

## 🚀 Características

- ✅ Interfaz moderna y responsiva
- ✅ Gestión completa de vehículos (CRUD)
- ✅ Cotizador de alquiler con descuentos
- ✅ Vista de detalles de vehículos
- ✅ Cálculo de seguros
- ✅ Integración con API REST

## 📋 Requisitos previos

- Node.js 16+ 
- npm 8+

## 🔧 Instalación

### Opción 1: Con Maven (Recomendado)

El frontend se compila automáticamente al ejecutar Maven:

```bash
mvn clean package
```

Maven ejecutará:
1. Descarga de Node.js y npm
2. `npm install` - Instala dependencias
3. `npm run build` - Compila React para producción
4. Copia los archivos a `target/classes/static/`

### Opción 2: Desarrollo Local

Para desarrollo con hot-reload:

```bash
cd frontend
npm install
npm start
```

Luego abre [http://localhost:3000](http://localhost:3000)

**Nota:** El backend debe estar ejecutándose en `http://localhost:8081`

## 📁 Estructura del Proyecto

```
frontend/
├── public/
│   └── index.html              # HTML principal
├── src/
│   ├── components/
│   │   ├── Header.js           # Encabezado
│   │   ├── VehiculoGrid.js     # Tabla de vehículos
│   │   ├── FormularioVehiculo.js   # Formulario CRUD
│   │   ├── CotizadorModal.js   # Modal de cotización
│   │   └── DetalleModal.js     # Modal de detalles
│   ├── hooks/
│   │   └── useVehiculos.js     # Hook para gestionar API
│   ├── services/
│   │   └── api.js              # Cliente HTTP (axios)
│   ├── App.js                  # Componente principal
│   ├── App.css                 # Estilos globales
│   ├── index.js                # Punto de entrada
│   └── index.css               # Estilos iniciales
├── package.json                # Dependencias
└── .gitignore

```

## 🎯 Componentes Principales

### Header
Encabezado con logo y título de la aplicación.

### VehiculoGrid
Tabla que muestra todos los vehículos con acciones (ver, cotizar, editar, eliminar).

### FormularioVehiculo
Modal para crear y editar vehículos con validación de formulario.

### CotizadorModal
Calcula el costo de alquiler con opción de descuento.

### DetalleModal
Muestra información completa del vehículo incluyendo datos de seguro.

## 🪝 Hooks Personalizados

### useVehiculos
Gestiona el estado de vehículos y las llamadas a la API:
- `cargarVehiculos()`
- `agregarVehiculo(datos)`
- `actualizarVehiculo(id, datos)`
- `eliminarVehiculo(id)`
- `refrescar()`

## 🌐 Integración con API

El frontend se conecta a los siguientes endpoints REST:

```
GET    /api/vehiculos              # Obtener todos
POST   /api/vehiculos              # Crear
GET    /api/vehiculos/{id}         # Obtener por ID
PUT    /api/vehiculos/{id}         # Actualizar
DELETE /api/vehiculos/{id}         # Eliminar
GET    /api/vehiculos/{id}/cotizar # Cotizar
GET    /api/vehiculos/{id}/seguro  # Datos de seguro
```

## 🎨 Estilos

- **Color Primario:** #1565C0 (Azul)
- **Color Secundario:** #2E7D32 (Verde)
- **Color Acento:** #E65100 (Naranja)
- **Formato de Moneda:** COP (Pesos Colombianos)

## 📦 Dependencias

- **react**: Framework UI
- **react-dom**: Renderizado
- **axios**: Cliente HTTP
- **react-icons**: Iconos

## 🛠️ Scripts Disponibles

```bash
npm start       # Inicia servidor de desarrollo
npm run build   # Compila para producción
npm test        # Ejecuta tests
npm run eject   # Expone configuración (no reversible)
```

## 🚀 Despliegue

### En Producción

```bash
mvn clean package -DskipTests
java -jar target/gestion-vehicular-1.0.0.jar
```

Luego accede a: [http://localhost:8081](http://localhost:8081)

## 🔐 Configuración CORS

El backend está configurado para aceptar solicitudes desde `http://localhost:3000` en desarrollo.

Para producción, modifica la configuración en `VehiculoControlador.java`:

```java
@CrossOrigin(origins = "https://tu-dominio.com", ...)
```

## 📝 Licencia

MIT
