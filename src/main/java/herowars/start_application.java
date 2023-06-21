package herowars;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;


public class start_application extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        try {
            SoundThread soundThread = new SoundThread();
            soundThread.init("src/main/resources/music/musik.wav");
            Thread thread= new Thread(soundThread);
            thread.start();

            Parent root = FXMLLoader.load(getClass().getResource("/fxml/mainScreen.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setResizable(false);
            stage.setTitle("HeroWars");
            stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }
    }

    public static void main(String[] args) {
        launch();
    }
}