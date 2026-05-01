package co.edu.poli.actividad10;

import co.edu.poli.contexto6.modelo.Maquina;
import co.edu.poli.contexto6.servicios.Motor;
import co.edu.poli.contexto6.modelo.Nave;
import co.edu.poli.contexto6.modelo.Satelite;
import co.edu.poli.contexto6.servicios.ImplementacionOperacionCRUD;
import co.edu.poli.contexto6.servicios.OperacionArchivo;
import co.edu.poli.contexto6.servicios.OperacionCRUD;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import co.edu.poli.contexto6.vista.App;


public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    // ── Ruta del archivo ──────────────────────────────────────────────────────
    private static final String PATH   = "src/datos/";
    private static final String NOMBRE = "maquinas";

    // ── Servicios ─────────────────────────────────────────────────────────────
    private final OperacionCRUD    crud    = new ImplementacionOperacionCRUD();
    private final OperacionArchivo archivo = (OperacionArchivo) crud;

    // ════════════════════════════════════════════════════════════════════════════
    //  CAMPOS FXML – Nave
    // ════════════════════════════════════════════════════════════════════════════
    @FXML private TextField naveId;
    @FXML private TextField naveTipo;
    @FXML private TextField naveVelocidad;
    @FXML private TextField naveCapacidad;
    @FXML private TextField naveUbicacion;
    @FXML private TextField naveEnergia;

    // ════════════════════════════════════════════════════════════════════════════
    //  CAMPOS FXML – Satelite
    // ════════════════════════════════════════════════════════════════════════════
    @FXML private TextField sateliteId;
    @FXML private TextField sateliteUbicacion;
    @FXML private TextField sateliteEnergia;

    // ════════════════════════════════════════════════════════════════════════════
    //  CAMPOS FXML – Motor
    // ════════════════════════════════════════════════════════════════════════════
    @FXML private TextField motorId;
    @FXML private TextField motorColor;
    @FXML private TextField motorMaterial;
    @FXML private TextField motorPotencia;
    @FXML private TextField motorUbicacion;
    @FXML private TextField motorEnergia;

    // ════════════════════════════════════════════════════════════════════════════
    //  CAMPOS FXML – Operaciones generales
    // ════════════════════════════════════════════════════════════════════════════
    @FXML private TextField idModificar;   // ID actual a modificar
    @FXML private TextField idNuevo;       // Nuevo ID
    @FXML private TextField idEliminar;   // ID a eliminar

    // ════════════════════════════════════════════════════════════════════════════
    //  TABLA
    // ════════════════════════════════════════════════════════════════════════════
    @FXML private TableView<Maquina>           tabla;
    @FXML private TableColumn<Maquina, String> colId;
    @FXML private TableColumn<Maquina, String> colUbicacion;
    @FXML private TableColumn<Maquina, String> colEnergia;
    @FXML private TableColumn<Maquina, String> colTipo;
    @FXML private TableColumn<Maquina, String> colVelocidad;
    @FXML private TableColumn<Maquina, String> colCapacidad;
    @FXML private TableColumn<Maquina, String> colColor;
    @FXML private TableColumn<Maquina, String> colMaterial;
    @FXML private TableColumn<Maquina, String> colPotencia;

    // ════════════════════════════════════════════════════════════════════════════
    //  INITIALIZE
    // ════════════════════════════════════════════════════════════════════════════
    @FXML
    public void initialize() {
        colId.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getId()));
        colUbicacion.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getUbicacion()));
        colEnergia.setCellValueFactory(c ->
                new SimpleStringProperty(String.valueOf(c.getValue().getEnergia())));

        // Columnas específicas de Nave
        colTipo.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Nave ? ((Nave) m).getTipo() : "");
        });
        colVelocidad.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Nave ? String.valueOf(((Nave) m).getVelocidad()) : "");
        });
        colCapacidad.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Nave ? String.valueOf(((Nave) m).getCapacidad()) : "");
        });

        // Columnas específicas de Motor
        colColor.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Motor ? ((Motor) m).getColor() : "");
        });
        colMaterial.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Motor ? ((Motor) m).getMaterial() : "");
        });
        colPotencia.setCellValueFactory(c -> {
            Maquina m = c.getValue();
            return new SimpleStringProperty(m instanceof Motor ? ((Motor) m).getPotencia() : "");
        });

        refrescarTabla();
    }

    // ════════════════════════════════════════════════════════════════════════════
    //  ACCIONES – Botones
    // ════════════════════════════════════════════════════════════════════════════

    @FXML
    private void crearNave() {
        try {
            String id        = validarTexto(naveId,        "ID Nave");
            String tipo      = validarTexto(naveTipo,      "Tipo");
            double velocidad = validarDouble(naveVelocidad,"Velocidad");
            int    capacidad = validarInt(naveCapacidad,   "Capacidad");
            String ubicacion = validarTexto(naveUbicacion, "Ubicacion");
            double energia   = validarDouble(naveEnergia,  "Energia");

            Nave nave = new Nave(velocidad, id, tipo, capacidad);
            nave.setUbicacion(ubicacion);
            nave.setEnergia(energia);

            mostrarInfo(crud.crear(nave));
            limpiarCamposNave();
            refrescarTabla();

        } catch (Exception e) {
            mostrarError("Crear Nave", e.getMessage());
        }
    }

    @FXML
    private void crearSatelite() {
        try {
            String id        = validarTexto(sateliteId,        "ID Satelite");
            String ubicacion = validarTexto(sateliteUbicacion, "Ubicacion");
            double energia   = validarDouble(sateliteEnergia,  "Energia");

            Satelite sat = new Satelite(id);
            sat.setUbicacion(ubicacion);
            sat.setEnergia(energia);

            mostrarInfo(crud.crear(sat));
            limpiarCamposSatelite();
            refrescarTabla();

        } catch (Exception e) {
            mostrarError("Crear Satelite", e.getMessage());
        }
    }

    @FXML
    private void crearMotor() {
        try {
            String id        = validarTexto(motorId,        "ID Motor");
            String color     = validarTexto(motorColor,     "Color");
            String material  = validarTexto(motorMaterial,  "Material");
            String potencia  = validarTexto(motorPotencia,  "Potencia");
            String ubicacion = validarTexto(motorUbicacion, "Ubicacion");
            double energia   = validarDouble(motorEnergia,  "Energia");

            Motor motor = new Motor(color, material, potencia);
            motor.setId(id);
            motor.setUbicacion(ubicacion);
            motor.setEnergia(energia);

            mostrarInfo(crud.crear(motor));
            limpiarCamposMotor();
            refrescarTabla();

        } catch (Exception e) {
            mostrarError("Crear Motor", e.getMessage());
        }
    }

    @FXML
    private void modificar() {
        try {
            String idViejo = validarTexto(idModificar, "ID actual");
        String idNew   = validarTexto(idNuevo,     "Nuevo ID");

        // Buscar el objeto original
        Maquina original = crud.leerUno(idViejo);
        if (original == null) {
            mostrarError("Modificar", "No se encontró objeto con ID: " + idViejo);
            return;
        }

        // Clonar con el nuevo ID según el tipo real del objeto
        Maquina actualizado;

        if (original instanceof Nave) {
            Nave n = (Nave) original;
            Nave nueva = new Nave(n.getVelocidad(), idNew, n.getTipo(), n.getCapacidad());
            nueva.setUbicacion(n.getUbicacion());
            nueva.setEnergia(n.getEnergia());
            actualizado = nueva;

        } else if (original instanceof Motor) {
            Motor mo = (Motor) original;
            Motor nuevoM = new Motor(mo.getColor(), mo.getMaterial(), mo.getPotencia());
            nuevoM.setId(idNew);
            nuevoM.setUbicacion(mo.getUbicacion());
            nuevoM.setEnergia(mo.getEnergia());
            actualizado = nuevoM;

        } else {
            // Satelite u otro tipo
            Satelite sat = (Satelite) original;
            Satelite nuevoS = new Satelite(idNew);
            nuevoS.setUbicacion(sat.getUbicacion());
            nuevoS.setEnergia(sat.getEnergia());
            actualizado = nuevoS;
        }

        mostrarInfo(crud.modificar(idViejo, actualizado));

        idModificar.clear();
        idNuevo.clear();
        refrescarTabla();

    } catch (Exception e) {
        mostrarError("Modificar", e.getMessage());
    }
    }

    @FXML
    private void eliminar() {
        try {
            String id = validarTexto(idEliminar, "ID");

            Maquina eliminado = crud.eliminar(id);
            if (eliminado != null) {
                mostrarInfo("Eliminado: " + eliminado);
            } else {
                mostrarError("Eliminar", "No se encontro objeto con ID: " + id);
            }

            idEliminar.clear();
            refrescarTabla();

        } catch (Exception e) {
            mostrarError("Eliminar", e.getMessage());
        }
    }

    @FXML
    private void serializar() {
        try {
            String resultado = archivo.serializar(crud.leerTodos(), PATH, NOMBRE);
            mostrarInfo(resultado);
        } catch (IOException e) {
            mostrarError("Serializar", e.getMessage());
        }
    }

    @FXML
    private void deserializar() {
        try {
            Maquina[] cargados = archivo.deserializar(PATH, NOMBRE);
            if (cargados == null) {
                mostrarError("Deserializar", "No se pudo cargar el archivo.");
                return;
            }
            // Cargar en la lista observable directamente
            ObservableList<Maquina> items = FXCollections.observableArrayList();
            for (Maquina m : cargados) {
                if (m != null) items.add(m);
            }
            tabla.setItems(items);
            mostrarInfo("Archivo cargado correctamente. Registros: " + items.size());
        } catch (IOException | ClassNotFoundException e) {
            mostrarError("Deserializar", e.getMessage());
        }
    }

    @FXML
    private void salir() {
        Stage stage = (Stage) tabla.getScene().getWindow();
        stage.close();
    }

    // ════════════════════════════════════════════════════════════════════════════
    //  UTILIDADES PRIVADAS
    // ════════════════════════════════════════════════════════════════════════════

    private void refrescarTabla() {
        Maquina[] lista = crud.leerTodos();
        ObservableList<Maquina> items = FXCollections.observableArrayList();
        for (Maquina m : lista) {
            if (m != null) items.add(m);
        }
        tabla.setItems(items);
    }

    private String validarTexto(TextField tf, String campo) {
        String val = tf.getText().trim();
        if (val.isEmpty()) throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacío.");
        return val;
    }

    private double validarDouble(TextField tf, String campo) {
        try {
            double val = Double.parseDouble(tf.getText().trim());
            if (val < 0) throw new IllegalArgumentException("El campo '" + campo + "' no puede ser negativo.");
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + campo + "' debe ser un número decimal válido.");
        }
    }

    private int validarInt(TextField tf, String campo) {
        try {
            int val = Integer.parseInt(tf.getText().trim());
            if (val < 0) throw new IllegalArgumentException("El campo '" + campo + "' no puede ser negativo.");
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + campo + "' debe ser un número entero válido.");
        }
    }

    private void mostrarInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void mostrarError(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error - " + titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void limpiarCamposNave() {
        naveId.clear(); naveTipo.clear(); naveVelocidad.clear();
        naveCapacidad.clear(); naveUbicacion.clear(); naveEnergia.clear();
    }

    private void limpiarCamposSatelite() {
        sateliteId.clear(); sateliteUbicacion.clear(); sateliteEnergia.clear();
    }

    private void limpiarCamposMotor() {
        motorId.clear(); motorColor.clear(); motorMaterial.clear();
        motorPotencia.clear(); motorUbicacion.clear(); motorEnergia.clear();
    }
}
