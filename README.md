# 🚗 Gestión Vehicular — Spring Boot + Vaadin

Sistema full-stack de gestión vehicular que implementa los **4 pilares de la POO en Java**
con interfaz de usuario construida con **Vaadin** y backend en **Spring Boot**.

---

## ✅ Cumplimiento de criterios de evaluación

| # | Criterio | Dónde se implementa |
|---|----------|---------------------|
| 1 | Compila y ejecuta sin errores | `GestionVehicularApplication.java` — arranque limpio |
| 2 | Superclase + subclases con `extends` | `Vehiculo` (abstract) ← `AutoMovil`, `Motocicleta`, `CamionCarga` |
| 3 | Al menos una interfaz declarada | `Asegurable.java` — interfaz con 4 métodos |
| 4 | Clase implementa interfaz con `implements` | `Vehiculo implements Asegurable` → todas las subclases |
| 5 | Sobrecarga de métodos | `cotizarAlquiler(int)`, `cotizarAlquiler(int, double)`, `cotizarAlquiler(int, double, boolean)` en `Vehiculo`; `calcularCostoSeguro()` / `calcularCostoSeguro(int)` en `Asegurable`; métodos propios en cada subclase |
| 6 | Sobrecarga de constructores | `Vehiculo` tiene 3 constructores; cada subclase tiene 2 constructores |
| 7 | Métodos bien definidos | Tipos de retorno explícitos, nombres descriptivos, parámetros claros en todas las clases |
| 8 | Constructores inicializan atributos | Validaciones en `Vehiculo` + inicialización completa con valores por defecto |
| 9 | Lógica de negocio funcional | CRUD completo + cotizador con descuento + seguro + datos iniciales en `VehiculoServicio` |
| 10 | Encapsulamiento con modificadores | Atributos `private` + getters/setters con validación en `Vehiculo` y subclases |
| 11 | Código organizado y legible | Arquitectura en capas: `modelo/`, `repositorio/`, `servicio/`, `vistas/` |
| 12 | Interfaz de usuario con **Vaadin** | `MainView.java` — Grid, Dialogs, Forms, Notifications en Vaadin |
| 13 | Estilo de codificación consistente | JavaDoc, convenciones Java, separación de responsabilidades |

---

## 🗂️ Estructura del proyecto

```
GestionVehicular/
├── pom.xml                                        ← Spring Boot 3 + Vaadin 24
└── src/main/java/com/vehiculos/
    ├── GestionVehicularApplication.java           ← Arranque Spring Boot
    ├── modelo/
    │   ├── Asegurable.java                        ← Interfaz (Criterio 3)
    │   ├── Vehiculo.java                          ← Clase abstracta superclase (Criterio 2)
    │   ├── AutoMovil.java                         ← Subclase (Criterio 2)
    │   ├── Motocicleta.java                       ← Subclase (Criterio 2)
    │   └── CamionCarga.java                       ← Subclase (Criterio 2)
    ├── repositorio/
    │   └── VehiculoRepositorio.java               ← Almacén en memoria
    ├── servicio/
    │   └── VehiculoServicio.java                  ← Lógica de negocio (Criterio 9)
    └── vistas/
        └── MainView.java                          ← UI con Vaadin (Criterio 12)
```

---

## 🧩 Pilares POO implementados

| Pilar | Dónde |
|-------|-------|
| **Encapsulamiento** | Atributos `private` en `Vehiculo` y subclases; acceso solo por getters/setters con validación |
| **Abstracción** | `Vehiculo` es `abstract`; interfaz `Asegurable` define contratos |
| **Herencia** | `AutoMovil`, `Motocicleta`, `CamionCarga` extienden `Vehiculo` con `super()` |
| **Polimorfismo** | `calcularTarifaDiaria()`, `calcularCostoSeguro()` y `getTipoCobertura()` se comportan diferente en cada subclase |

---

## ▶️ Cómo ejecutar

### Requisitos
- **Java 21** (o mínimo Java 17)
- **Maven 3.8+** (o usar el wrapper `./mvnw`)

### Opción A — IntelliJ IDEA
1. Abre la carpeta `GestionVehicular/` como proyecto Maven.
2. Espera a que IntelliJ descargue las dependencias (Vaadin puede tardar la primera vez).
3. Ejecuta `GestionVehicularApplication.java` → botón ▶.
4. Abre el navegador en `http://localhost:8080`.

### Opción B — Terminal
```bash
cd GestionVehicular
./mvnw spring-boot:run
```
Luego abre `http://localhost:8080`.

> ⚠️ **Primera ejecución**: Vaadin descarga assets de frontend (~200 MB). Puede tardar 2-3 minutos. Las siguientes ejecuciones son rápidas.

---

## 🖥️ Funcionalidades de la UI (Vaadin)

- ✅ Tabla con todos los vehículos registrados (Grid interactiva)
- ✅ Registrar AutoMóvil, Motocicleta y Camión con formularios específicos
- ✅ Ver detalle completo de cada vehículo (Dialog)
- ✅ Cotizador de alquiler: días + descuento + seguro opcional
- ✅ Eliminar vehículo con confirmación
- ✅ Notificaciones de éxito y error
- ✅ 3 vehículos de ejemplo precargados al iniciar

---

## 📋 Sobrecarga de métodos — resumen rápido

```java
// En Vehiculo.java — 3 sobrecargas de cotizarAlquiler:
vehiculo.cotizarAlquiler(7);                        // solo días
vehiculo.cotizarAlquiler(7, 10.0);                  // días + descuento %
vehiculo.cotizarAlquiler(7, 10.0, true);            // días + descuento + seguro

// En Asegurable.java — 2 sobrecargas:
vehiculo.calcularCostoSeguro();                     // mensual base
vehiculo.calcularCostoSeguro(3);                    // para N meses

// En AutoMovil.java:
auto.esAptoParaPasajeros(5);                        // sin equipaje
auto.esAptoParaPasajeros(5, true);                  // con equipaje extra

// En Motocicleta.java:
moto.esAptaParaRuta("carretera");                   // sin clima
moto.esAptaParaRuta("carretera", true);             // con lluvia

// En CamionCarga.java:
camion.puedeTransportarCarga(10.0);                 // sin margen
camion.puedeTransportarCarga(10.0, 15.0);           // con margen de seguridad %
```
# GestionVehicular
