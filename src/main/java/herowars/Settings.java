package herowars;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.io.IOException;

public class Settings{

    private static Logger log = LogManager.getLogger(Settings.class);

    @FXML
    private ToggleButton toggle_mute;
    @FXML
    private Slider slider;
    @FXML
    private Label label;

    private float originalVolume;
    private float currentVolume;

    public void initialize() {

        slider.setMin(0.0);
        slider.setMax(1.0);
        slider.setValue(0.25);
        slider.setBlockIncrement(0.01);

        //Eventhandler für den Schieberegler der Musiklautstärke
        slider.valueProperty().addListener((observableValue, oldValue, newValue) -> {

            label.setText(Double.toString(slider.getValue() * 100));

            currentVolume=(float)slider.getValue();
            AudioSingleton.getInstance().setVolume(currentVolume);
            log.info("Musiklautstaerke: "+ (currentVolume)*100);
        });

    }

   @FXML //ToggleButton um Musik stumm zu schalten
    public void toggleMute(ActionEvent event){
        if (toggle_mute.isSelected()) {
            // Sound stummschalten
            originalVolume = currentVolume;
            AudioSingleton.getInstance().setVolume(0.0f);
            label.setText("0");
            log.info("Sound stummgeschaltet");
        } else {
            // Lautstärke wiederherstellen
            AudioSingleton.getInstance().setVolume(originalVolume);
            label.setText(Double.toString(slider.getValue() * 100));
            log.info("Lautstärke wiederhergestellt: " + (originalVolume * 100));
        }
    }

    //Springt zum Hauptmenü, wenn der "Back" Button gedrückt wurde
    public void goBack(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/mainScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("Hauptmenue aufgerufen");
    }


}
