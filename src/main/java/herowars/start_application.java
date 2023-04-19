package herowars;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.GuiDriver;


public class start_application extends Application {

    private static Logger log = LogManager.getLogger(GuiDriver.class);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage mainStage) {


        mainStage.setTitle("HeroWars");

        mainStage.setWidth(800);
        mainStage.setHeight(600);

        Button button1 = new Button("start game");
        Button button2 = new Button("quiet game");
        Button button3 = new Button("settings");

        VBox vbox = new VBox(button1, button2,button3);

        Scene scene = new Scene(vbox, 400, 100);
        mainStage.setScene(scene);
        mainStage.show();


        button1.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                // Erstelle das neue Fenster
                Stage newWindow = new Stage();
                newWindow.setTitle("Neues Fenster");

                // Füge einen Text zur Szene des neuen Fensters hinzu
                newWindow.setWidth(800);
                newWindow.setHeight(600);

                // Zeige das neue Fenster an & schieße das alte
                newWindow.show();
                mainStage.close();

            }
        });


        button2.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                // Schließe das Hauptfenster
                mainStage.close();
            }
        });



    }
}
