package com.vehiculos.controlador;

import com.vehiculos.modelo.Vehiculo;
import com.vehiculos.servicio.VehiculoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestión de vehículos.
 * Expone endpoints para que el frontend React consuma los datos.
 */
@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class VehiculoControlador {

    @Autowired
    private VehiculoServicio servicio;

    /**
     * Obtiene todos los vehículos.
     * GET /api/vehiculos
     */
    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodos() {
        try {
            List<Vehiculo> vehiculos = servicio.obtenerTodos();
            return ResponseEntity.ok(vehiculos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Obtiene un vehículo por ID.
     * GET /api/vehiculos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        try {
            Vehiculo vehiculo = servicio.obtenerPorId(id);
            return vehiculo != null ? ResponseEntity.ok(vehiculo) : ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Guarda un nuevo vehículo.
     * POST /api/vehiculos
     */
    @PostMapping
    public ResponseEntity<Vehiculo> guardar(@RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo guardado = servicio.guardar(vehiculo);
            return ResponseEntity.ok(guardado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Actualiza un vehículo existente.
     * PUT /api/vehiculos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo vehiculo) {
        try {
            vehiculo.setId(id);
            Vehiculo actualizado = servicio.actualizar(vehiculo);
            return ResponseEntity.ok(actualizado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Elimina un vehículo.
     * DELETE /api/vehiculos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            servicio.eliminar(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Cotiza el alquiler sin descuento.
     * GET /api/vehiculos/{id}/cotizar?dias=5
     */
    @GetMapping("/{id}/cotizar")
    public ResponseEntity<CotizacionResponse> cotizarAlquiler(@PathVariable Long id, @RequestParam int dias) {
        try {
            Vehiculo vehiculo = servicio.obtenerPorId(id);
            if (vehiculo == null) return ResponseEntity.notFound().build();
            double total = vehiculo.cotizarAlquiler(dias);
            return ResponseEntity.ok(new CotizacionResponse(total, dias, false));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Cotiza con descuento.
     * GET /api/vehiculos/{id}/cotizar?dias=5&descuento=0.1
     */
    @GetMapping("/{id}/cotizar-descuento")
    public ResponseEntity<CotizacionResponse> cotizarConDescuento(@PathVariable Long id, 
                                                                   @RequestParam int dias, 
                                                                   @RequestParam double descuento) {
        try {
            Vehiculo vehiculo = servicio.obtenerPorId(id);
            if (vehiculo == null) return ResponseEntity.notFound().build();
            double total = vehiculo.cotizarAlquiler(dias, descuento);
            return ResponseEntity.ok(new CotizacionResponse(total, dias, true, descuento));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Calcula el costo de seguro.
     * GET /api/vehiculos/{id}/seguro
     */
    @GetMapping("/{id}/seguro")
    public ResponseEntity<SeguroResponse> calcularSeguro(@PathVariable Long id) {
        try {
            Vehiculo vehiculo = servicio.obtenerPorId(id);
            if (vehiculo == null) return ResponseEntity.notFound().build();
            double costo = vehiculo.calcularCostoSeguro();
            return ResponseEntity.ok(new SeguroResponse(costo, vehiculo.isAsegurado()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * DTO para respuesta de cotización
     */
    public static class CotizacionResponse {
        public double total;
        public int dias;
        public boolean conDescuento;
        public double porcentajeDescuento;

        public CotizacionResponse(double total, int dias, boolean conDescuento) {
            this.total = total;
            this.dias = dias;
            this.conDescuento = conDescuento;
        }

        public CotizacionResponse(double total, int dias, boolean conDescuento, double porcentajeDescuento) {
            this.total = total;
            this.dias = dias;
            this.conDescuento = conDescuento;
            this.porcentajeDescuento = porcentajeDescuento;
        }
    }

    /**
     * DTO para respuesta de seguro
     */
    public static class SeguroResponse {
        public double costo;
        public boolean asegurado;

        public SeguroResponse(double costo, boolean asegurado) {
            this.costo = costo;
            this.asegurado = asegurado;
        }
    }
}
