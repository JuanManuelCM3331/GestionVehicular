package com.vehiculos.vistas;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vehiculos.modelo.*;
import com.vehiculos.servicio.VehiculoServicio;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;

/**
 * Vista principal con interfaz Vaadin.
 * Criterio 12: Interfaz de usuario implementada con Vaadin.
 * Criterio 13: Código consistente y con buenas prácticas.
 */
@Route("")
@PageTitle("Gestión Vehicular")
public class MainView extends VerticalLayout {

    private final VehiculoServicio servicio;
    private final Grid<Vehiculo> grilla = new Grid<>(Vehiculo.class, false);
    private static final NumberFormat FORMATO_PESOS =
            NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

    public MainView(VehiculoServicio servicio) {
        this.servicio = servicio;
        setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(crearEncabezado(), crearBarraAcciones(), crearGrilla());
        actualizarGrilla();
    }

    // ─── Encabezado ──────────────────────────────────────────────────────────

    private Component crearEncabezado() {
        HorizontalLayout header = new HorizontalLayout();
        header.setWidthFull();
        header.setAlignItems(FlexComponent.Alignment.CENTER);

        Icon iconoAuto = VaadinIcon.CAR.create();
        iconoAuto.setSize("36px");
        iconoAuto.setColor("#1565C0");

        VerticalLayout textos = new VerticalLayout();
        textos.setPadding(false);
        textos.setSpacing(false);

        H1 titulo = new H1("🚗 Gestión Vehicular");
        titulo.getStyle().set("margin", "0").set("font-size", "1.8rem").set("color", "#1565C0");

        Paragraph subtitulo = new Paragraph("Sistema de administración de vehículos con POO en Java");
        subtitulo.getStyle().set("margin", "0").set("color", "#666");

        textos.add(titulo, subtitulo);
        header.add(iconoAuto, textos);
        header.getStyle()
                .set("background", "linear-gradient(135deg, #E3F2FD 0%, #BBDEFB 100%)")
                .set("padding", "20px")
                .set("border-radius", "12px");
        return header;
    }

    // ─── Barra de acciones ───────────────────────────────────────────────────

    private Component crearBarraAcciones() {
        HorizontalLayout barra = new HorizontalLayout();
        barra.setAlignItems(FlexComponent.Alignment.CENTER);

        Button btnAuto = new Button("+ AutoMóvil", VaadinIcon.CAR.create(),
                e -> abrirFormularioRegistro("AutoMovil"));
        btnAuto.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnAuto.getStyle().set("background-color", "#1565C0");

        Button btnMoto = new Button("+ Motocicleta", VaadinIcon.ROAD.create(),
                e -> abrirFormularioRegistro("Motocicleta"));
        btnMoto.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnMoto.getStyle().set("background-color", "#2E7D32");

        Button btnCamion = new Button("+ Camión", VaadinIcon.TRUCK.create(),
                e -> abrirFormularioRegistro("CamionCarga"));
        btnCamion.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnCamion.getStyle().set("background-color", "#E65100");

        Button btnRefrescar = new Button("Actualizar", VaadinIcon.REFRESH.create(),
                e -> actualizarGrilla());
        btnRefrescar.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        barra.add(btnAuto, btnMoto, btnCamion, btnRefrescar);
        return barra;
    }

    // ─── Grilla de vehículos ─────────────────────────────────────────────────

    private Component crearGrilla() {
        grilla.setSizeFull();
        grilla.setMinHeight("400px");

        grilla.addColumn(Vehiculo::getTipoVehiculo).setHeader("Tipo").setWidth("120px").setFlexGrow(0);
        grilla.addColumn(Vehiculo::getPlaca).setHeader("Placa").setWidth("110px").setFlexGrow(0);
        grilla.addColumn(Vehiculo::getMarca).setHeader("Marca").setFlexGrow(1);
        grilla.addColumn(Vehiculo::getModelo).setHeader("Modelo").setFlexGrow(1);
        grilla.addColumn(Vehiculo::getAnio).setHeader("Año").setWidth("80px").setFlexGrow(0);
        grilla.addColumn(Vehiculo::getPropietario).setHeader("Propietario").setFlexGrow(2);
        grilla.addColumn(v -> FORMATO_PESOS.format(v.calcularTarifaDiaria()))
                .setHeader("Tarifa/Día").setFlexGrow(1);
        grilla.addColumn(v -> v.isAsegurado() ? "✅ Sí" : "❌ No")
                .setHeader("Asegurado").setWidth("100px").setFlexGrow(0);

        grilla.addComponentColumn(vehiculo -> {
            HorizontalLayout acciones = new HorizontalLayout();
            acciones.setSpacing(false);

            Button btnVer = new Button(VaadinIcon.EYE.create(), e -> abrirDetalle(vehiculo));
            btnVer.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            btnVer.getElement().setAttribute("title", "Ver detalle");

            Button btnCotizar = new Button(VaadinIcon.CALC.create(), e -> abrirCotizador(vehiculo));
            btnCotizar.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            btnCotizar.getStyle().set("color", "#1565C0");
            btnCotizar.getElement().setAttribute("title", "Cotizar alquiler");

            Button btnEliminar = new Button(VaadinIcon.TRASH.create(),
                    e -> confirmarEliminacion(vehiculo));
            btnEliminar.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ERROR,
                    ButtonVariant.LUMO_SMALL);
            btnEliminar.getElement().setAttribute("title", "Eliminar");

            acciones.add(btnVer, btnCotizar, btnEliminar);
            return acciones;
        }).setHeader("Acciones").setWidth("140px").setFlexGrow(0);

        grilla.getStyle()
                .set("border-radius", "8px")
                .set("box-shadow", "0 2px 8px rgba(0,0,0,0.1)");

        return grilla;
    }

    private void actualizarGrilla() {
        grilla.setItems(servicio.listarTodos());
    }

    // ─── Formulario de registro ──────────────────────────────────────────────

    private void abrirFormularioRegistro(String tipo) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Registrar " + tipo);
        dialog.setWidth("500px");

        VerticalLayout form = new VerticalLayout();
        form.setPadding(false);

        TextField campoPlaca = new TextField("Placa");
        campoPlaca.setWidthFull();
        campoPlaca.setPlaceholder("Ej: ABC123");

        TextField campoMarca = new TextField("Marca");
        campoMarca.setWidthFull();

        TextField campoModelo = new TextField("Modelo");
        campoModelo.setWidthFull();

        IntegerField campoAnio = new IntegerField("Año");
        campoAnio.setWidthFull();
        campoAnio.setValue(2023);

        NumberField campoPrecio = new NumberField("Precio base ($)");
        campoPrecio.setWidthFull();
        campoPrecio.setValue(0.0);

        TextField campoPropietario = new TextField("Propietario");
        campoPropietario.setWidthFull();

        form.add(campoPlaca, campoMarca, campoModelo, campoAnio, campoPrecio, campoPropietario);

        if ("AutoMovil".equals(tipo)) {
            IntegerField campoPuertas = new IntegerField("Número de puertas");
            campoPuertas.setWidthFull();
            campoPuertas.setValue(4);

            TextField campoCombustible = new TextField("Tipo de combustible");
            campoCombustible.setValue("Gasolina");
            campoCombustible.setWidthFull();

            ComboBox<String> campoAire = new ComboBox<>("Aire acondicionado");
            campoAire.setItems("Sí", "No");
            campoAire.setValue("No");
            campoAire.setWidthFull();

            form.add(campoPuertas, campoCombustible, campoAire);

            Button btnGuardar = new Button("Guardar", e -> {
                try {
                    AutoMovil auto = new AutoMovil(
                            campoPlaca.getValue(), campoMarca.getValue(),
                            campoModelo.getValue(), campoAnio.getValue(),
                            campoPrecio.getValue(), campoPropietario.getValue(),
                            campoPuertas.getValue(), campoCombustible.getValue(),
                            "Sí".equals(campoAire.getValue()));
                    servicio.registrarVehiculo(auto);
                    actualizarGrilla();
                    dialog.close();
                    mostrarExito("AutoMóvil registrado correctamente.");
                } catch (Exception ex) {
                    mostrarError(ex.getMessage());
                }
            });
            btnGuardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            dialog.getFooter().add(new Button("Cancelar", ev -> dialog.close()), btnGuardar);

        } else if ("Motocicleta".equals(tipo)) {
            IntegerField campoCilindraje = new IntegerField("Cilindraje (cc)");
            campoCilindraje.setValue(250);
            campoCilindraje.setWidthFull();

            ComboBox<String> campoTipoMoto = new ComboBox<>("Tipo de moto");
            campoTipoMoto.setItems("Estándar", "Deportiva", "Touring", "Scooter", "Enduro");
            campoTipoMoto.setValue("Estándar");
            campoTipoMoto.setWidthFull();

            ComboBox<String> campoTopCase = new ComboBox<>("Top case");
            campoTopCase.setItems("Sí", "No");
            campoTopCase.setValue("No");
            campoTopCase.setWidthFull();

            form.add(campoCilindraje, campoTipoMoto, campoTopCase);

            Button btnGuardar = new Button("Guardar", e -> {
                try {
                    Motocicleta moto = new Motocicleta(
                            campoPlaca.getValue(), campoMarca.getValue(),
                            campoModelo.getValue(), campoAnio.getValue(),
                            campoPrecio.getValue(), campoPropietario.getValue(),
                            campoCilindraje.getValue(), campoTipoMoto.getValue(),
                            "Sí".equals(campoTopCase.getValue()));
                    servicio.registrarVehiculo(moto);
                    actualizarGrilla();
                    dialog.close();
                    mostrarExito("Motocicleta registrada correctamente.");
                } catch (Exception ex) {
                    mostrarError(ex.getMessage());
                }
            });
            btnGuardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            dialog.getFooter().add(new Button("Cancelar", ev -> dialog.close()), btnGuardar);

        } else {
            NumberField campoCapacidad = new NumberField("Capacidad (toneladas)");
            campoCapacidad.setValue(5.0);
            campoCapacidad.setWidthFull();

            IntegerField campoEjes = new IntegerField("Número de ejes");
            campoEjes.setValue(2);
            campoEjes.setWidthFull();

            ComboBox<String> campoRefrigeracion = new ComboBox<>("Refrigeración");
            campoRefrigeracion.setItems("Sí", "No");
            campoRefrigeracion.setValue("No");
            campoRefrigeracion.setWidthFull();

            form.add(campoCapacidad, campoEjes, campoRefrigeracion);

            Button btnGuardar = new Button("Guardar", e -> {
                try {
                    CamionCarga camion = new CamionCarga(
                            campoPlaca.getValue(), campoMarca.getValue(),
                            campoModelo.getValue(), campoAnio.getValue(),
                            campoPrecio.getValue(), campoPropietario.getValue(),
                            campoCapacidad.getValue(), campoEjes.getValue(),
                            "Sí".equals(campoRefrigeracion.getValue()));
                    servicio.registrarVehiculo(camion);
                    actualizarGrilla();
                    dialog.close();
                    mostrarExito("Camión registrado correctamente.");
                } catch (Exception ex) {
                    mostrarError(ex.getMessage());
                }
            });
            btnGuardar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            dialog.getFooter().add(new Button("Cancelar", ev -> dialog.close()), btnGuardar);
        }

        dialog.add(form);
        dialog.open();
    }

    // ─── Detalle del vehículo ────────────────────────────────────────────────

    private void abrirDetalle(Vehiculo vehiculo) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Detalle: " + vehiculo.getPlaca());
        dialog.setWidth("480px");

        VerticalLayout contenido = new VerticalLayout();
        contenido.setPadding(false);

        contenido.add(crearFilaDetalle("Tipo", vehiculo.getTipoVehiculo()));
        contenido.add(crearFilaDetalle("Placa", vehiculo.getPlaca()));
        contenido.add(crearFilaDetalle("Marca", vehiculo.getMarca()));
        contenido.add(crearFilaDetalle("Modelo", vehiculo.getModelo()));
        contenido.add(crearFilaDetalle("Año", String.valueOf(vehiculo.getAnio())));
        contenido.add(crearFilaDetalle("Propietario", vehiculo.getPropietario()));
        contenido.add(crearFilaDetalle("Precio base", FORMATO_PESOS.format(vehiculo.getPrecioBase())));
        contenido.add(crearFilaDetalle("Tarifa/día", FORMATO_PESOS.format(vehiculo.calcularTarifaDiaria())));
        contenido.add(crearFilaDetalle("Seguro mensual", FORMATO_PESOS.format(vehiculo.calcularCostoSeguro())));
        contenido.add(crearFilaDetalle("Tipo cobertura", vehiculo.getTipoCobertura()));
        contenido.add(crearFilaDetalle("Asegurado", vehiculo.isAsegurado() ? "Sí ✅" : "No ❌"));

        dialog.add(contenido);
        dialog.getFooter().add(new Button("Cerrar", e -> dialog.close()));
        dialog.open();
    }

    private HorizontalLayout crearFilaDetalle(String etiqueta, String valor) {
        HorizontalLayout fila = new HorizontalLayout();
        fila.setWidthFull();

        Span lblEtiqueta = new Span(etiqueta + ":");
        lblEtiqueta.getStyle().set("font-weight", "bold").set("min-width", "140px").set("color", "#555");

        Span lblValor = new Span(valor);

        fila.add(lblEtiqueta, lblValor);
        fila.getStyle()
                .set("padding", "6px 0")
                .set("border-bottom", "1px solid #eee");
        return fila;
    }

    // ─── Cotizador ───────────────────────────────────────────────────────────

    private void abrirCotizador(Vehiculo vehiculo) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Cotizador — " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        dialog.setWidth("420px");

        VerticalLayout form = new VerticalLayout();
        form.setPadding(false);

        IntegerField campoDias = new IntegerField("Número de días");
        campoDias.setValue(7);
        campoDias.setMin(1);
        campoDias.setWidthFull();

        NumberField campoDescuento = new NumberField("Descuento (%)");
        campoDescuento.setValue(0.0);
        campoDescuento.setMin(0);
        campoDescuento.setMax(100);
        campoDescuento.setWidthFull();

        ComboBox<String> campoSeguro = new ComboBox<>("Incluir seguro");
        campoSeguro.setItems("No", "Sí");
        campoSeguro.setValue("No");
        campoSeguro.setWidthFull();

        Paragraph resultado = new Paragraph();
        resultado.getStyle()
                .set("font-size", "1.3rem")
                .set("font-weight", "bold")
                .set("color", "#1565C0")
                .set("text-align", "center")
                .set("background", "#E3F2FD")
                .set("padding", "12px")
                .set("border-radius", "8px")
                .set("margin-top", "8px");

        Button btnCotizar = new Button("Calcular", e -> {
            int dias = campoDias.getValue();
            double descuento = campoDescuento.getValue();
            boolean seguro = "Sí".equals(campoSeguro.getValue());
            double total = vehiculo.cotizarAlquiler(dias, descuento, seguro);
            resultado.setText("Total: " + FORMATO_PESOS.format(total));
        });
        btnCotizar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        btnCotizar.setWidthFull();

        form.add(campoDias, campoDescuento, campoSeguro, btnCotizar, resultado);
        dialog.add(form);
        dialog.getFooter().add(new Button("Cerrar", ev -> dialog.close()));
        dialog.open();
    }

    // ─── Confirmación de eliminación ─────────────────────────────────────────

    private void confirmarEliminacion(Vehiculo vehiculo) {
        ConfirmDialog confirm = new ConfirmDialog();
        confirm.setHeader("Eliminar vehículo");
        confirm.setText("¿Está seguro de eliminar el vehículo con placa " + vehiculo.getPlaca() + "?");
        confirm.setCancelable(true);
        confirm.setCancelText("Cancelar");
        confirm.setConfirmText("Eliminar");
        confirm.setConfirmButtonTheme("error primary");
        confirm.addConfirmListener(e -> {
            servicio.eliminarVehiculo(vehiculo.getPlaca());
            actualizarGrilla();
            mostrarExito("Vehículo eliminado.");
        });
        confirm.open();
    }

    // ─── Notificaciones ──────────────────────────────────────────────────────

    private void mostrarExito(String mensaje) {
        Notification n = Notification.show(mensaje, 3000, Notification.Position.BOTTOM_END);
        n.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

    private void mostrarError(String mensaje) {
        Notification n = Notification.show("Error: " + mensaje, 4000, Notification.Position.BOTTOM_END);
        n.addThemeVariants(NotificationVariant.LUMO_ERROR);
    }
}