package herowars;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javax.imageio.IIOParam;
import java.io.IOException;

public class Game extends start_application{

    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    protected Text congratsLabel;
    private static Logger log = LogManager.getLogger(Game.class);
    private IIOParam loader;

    public void mainScreen( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/mainScreen.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }

    public void help( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/help.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void help1( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/help1.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void help2( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/help2.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void help3( ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/help3.fxml"));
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

    //Öffne die Levelauswahl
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
        log.info("Level1 wurde gestartet");

        scene.setOnKeyPressed(this::handleKeyPress1);
    }
    public void switchLvl2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/level2.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("Level2 wurde gestartet");
        scene.setOnKeyPressed(this::handleKeyPress2);
    }
    public void switchLvl3(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/level3.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("Level3 wurde gestartet");
        scene.setOnKeyPressed(this::handleKeyPress3);
    }
    public void settings(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/settingsScreen.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        log.info("Settings aufgerufen");
    }
    public void showLabel(ActionEvent event)throws IOException{
        congratsLabel.setText("We are sure that any further level would be still easily beaten by you. " +
                "\n Congrats, you beat the game!");
    }
    private void handleKeyPress1(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            try {
                pause1();
                log.info("Pause Menü aufgreufen");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    private void handleKeyPress2(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            try {
                pause2();
                log.info("Pause Menü aufgreufen");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    private void handleKeyPress3(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            try {
                pause3();
                log.info("Pause Menü aufgreufen");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void pause1() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/pauseLvl1.fxml"));
        scene = new Scene(root);
        stage.setScene(scene);
    }
    public void pause2() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/pauseLvl2.fxml"));
        scene = new Scene(root);
        stage.setScene(scene);
    }
    public void pause3() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/pauseLvl3.fxml"));
        scene = new Scene(root);
        stage.setScene(scene);
    }
}




