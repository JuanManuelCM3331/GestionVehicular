# 🚀 Quick Start - Gestión Vehicular

## Opción 1: Desarrollo (Recomendado para desarrollo)

### Paso 1: Abre dos terminales

**Terminal 1 - Backend (en la carpeta raíz del proyecto)**
```bash
mvn spring-boot:run
```

**Terminal 2 - Frontend**
```bash
cd frontend
npm install
npm start
```

### Paso 2: Accede a la aplicación
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8081/api/vehiculos

---

## Opción 2: Producción (Un solo comando)

```bash
# En la raíz del proyecto
mvn clean package -DskipTests

# Luego ejecuta
java -jar target/gestion-vehicular-1.0.0.jar
```

Accede a: http://localhost:8081

---

## 📋 Requisitos

- **Java 21+** (para compilar)
- **Maven 3.8+** (para build)
- Node.js se descarga automáticamente con Maven

Verificar:
```bash
java -version
mvn -version
```

---

## 🎯 Funcionalidades

✅ **CRUD de Vehículos**: Crear, listar, editar y eliminar  
✅ **Tres tipos**: Automóviles, Motocicletas, Camiones  
✅ **Cotizador**: Calcula alquiler con/sin descuento  
✅ **Seguro**: Consulta información de cobertura  
✅ **Interfaz responsiva**: Funciona en desktop y móvil  

---

## 🏗️ Stack Tecnológico

| Capa | Tecnología | Versión |
|------|-----------|---------|
| Backend | Spring Boot | 3.2.5 |
| Java | Java | 21 |
| Frontend | React | 18.2.0 |
| HTTP | Axios | 1.6.2 |
| Build | Maven | 3.8+ |

---

## 📁 Estructura Clave

```
.
├── src/main/java/com/vehiculos/
│   ├── controlador/       → REST API
│   ├── modelo/            → Clases de negocio
│   ├── servicio/          → Lógica
│   └── repositorio/       → Datos
├── frontend/              → App React
│   ├── public/
│   ├── src/
│   │   ├── components/    → Componentes UI
│   │   ├── hooks/         → Lógica React
│   │   └── services/      → Cliente API
│   └── package.json
├── pom.xml                → Configuración Maven
└── README.md
```

---

## 🐛 Errores Comunes

**"mvn: command not found"**
- Instala Maven: https://maven.apache.org/

**"npm: command not found"** (en prod)
- Maven lo instala automáticamente
- O instala manualmente: https://nodejs.org

**"Cannot GET /"** en navegador
- Espera a que Maven compile React
- Ver console de Maven para ver progreso

**Conexión rechazada al backend**
- Asegúrate que backend esté corriendo en Terminal 1
- Verifica puerto 8081 no está en uso

---

## 💡 Tips

- Frontend en desarrollo se recarga automáticamente al cambiar código
- Backend reinicia con `Ctrl+C` + `mvn spring-boot:run`
- Abre DevTools (F12) para ver errores en consola
- Logs de backend aparecen en su terminal

---

## 📚 Más Información

- 📖 [Documentación Completa](README.md)
- 🔄 [Guía de Migración](MIGRATION.md)
- 📋 [Resumen Refactorización](REFACTORING_SUMMARY.md)
- 📱 [Frontend README](frontend/README.md)

---

¡Listo para empezar! 🎉
