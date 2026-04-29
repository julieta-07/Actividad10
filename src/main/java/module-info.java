module co.edu.poli.actividad10 {
    requires javafx.controls;
    requires javafx.fxml;
    
    opens co.edu.poli.actividad10 to javafx.fxml;
    opens co.edu.poli.contexto6.vista to javafx.fxml;
    opens co.edu.poli.contexto6.modelo to javafx.fxml;
    opens co.edu.poli.contexto6.servicios to javafx.fxml;
    
    exports co.edu.poli.contexto6.vista;
    exports co.edu.poli.actividad10;
}
