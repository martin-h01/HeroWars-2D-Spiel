package herowars;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

public class Game extends start_application{

    private Stage stage;
    private Scene scene;
    private Parent root;

    private static Logger log = LogManager.getLogger(Game.class);

    public void mainScreen( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/mainScreen.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    //Button close game
    public void closeApp(ActionEvent event) throws IOException {
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
        log.info("Programm wurde geschlossen");
    }

    //Start Game button
    public void switchLevel(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/level.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("Levelauswahl wurde aufgerufen");
    }

    public void switchLvl1(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/level1.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        scene.setOnKeyPressed(this::handleKeyPress);
    }
    public void switchLvl2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/level2.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        scene.setOnKeyPressed(this::handleKeyPress);
    }
    public void settings(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/settingsScreen.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("settings aufgerufen");
    }
    private void handleKeyPress(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            try {
                pause();
                log.info("Pause Menü aufgreufen");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void pause() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/pause.fxml"));
        scene = new Scene(root);
        stage.setScene(scene);

    }
}
