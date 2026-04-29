package co.edu.poli.actividad10;

import java.io.IOException;
import javafx.fxml.FXML;
import co.edu.poli.contexto6.vista.App;


public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
