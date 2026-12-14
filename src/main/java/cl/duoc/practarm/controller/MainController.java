package cl.duoc.practarm.controller;

import cl.duoc.practarm.App;
import cl.duoc.practarm.model.Arma;
import cl.duoc.practarm.model.Equipo;
import cl.duoc.practarm.model.Venta;
import cl.duoc.practarm.repository.VentaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtCantidad;
    @FXML private CheckBox chkAutomatica;
    @FXML private CheckBox chkCalibreAlto;
    @FXML private CheckBox chkBlindaje;
    @FXML private CheckBox chkNivel2;

    @FXML private TableView<Venta> tblVentas;
    @FXML private TableColumn<Venta, String> colCodigo;
    @FXML private TableColumn<Venta, String> colTipo;
    @FXML private TableColumn<Venta, String> colNombre;
    @FXML private TableColumn<Venta, Integer> colCantidad;
    @FXML private TableColumn<Venta, String> colEstado;
    @FXML private TableColumn<Venta, String> colCosto;

    @FXML private Label lblMensaje;

    private VentaRepository repositorio = App.getRepositorio();
    private ObservableList<Venta> datos = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(d -> new SimpleStringProperty("$" + Math.round(d.getValue().calcularCosto())));

        cmbTipo.getItems().addAll("Arma", "Equipo");
        cmbTipo.setValue("Arma");

        tblVentas.setItems(datos);
        datos.setAll(repositorio.listar());
    }

    @FXML
    private void onRegistrar() {
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            int precio = Integer.parseInt(txtPrecio.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            Venta venta;
            if (cmbTipo.getValue().equals("Arma")) {
                venta = new Arma(codigo, cantidad, nombre, precio,
                        chkAutomatica.isSelected(), chkCalibreAlto.isSelected());
            } else {
                venta = new Equipo(codigo, nombre, precio, cantidad,
                        chkBlindaje.isSelected(), chkNivel2.isSelected());
            }

            repositorio.agregar(venta);
            datos.setAll(repositorio.listar());
            lblMensaje.setText("Venta registrada: " + venta.resumen());

        } catch (NumberFormatException e) {
            lblMensaje.setText("Precio y cantidad deben ser números");
        } catch (IllegalArgumentException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Venta seleccionada = tblVentas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblMensaje.setText("Selecciona una venta para eliminar");
            return;
        }
        repositorio.eliminar(seleccionada.getId());
        datos.setAll(repositorio.listar());
        lblMensaje.setText("Venta eliminada");
    }
}