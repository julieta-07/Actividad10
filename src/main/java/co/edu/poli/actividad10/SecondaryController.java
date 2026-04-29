package co.edu.poli.actividad10;

import java.io.IOException;
import javafx.fxml.FXML;
import co.edu.poli.contexto6.vista.App;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}