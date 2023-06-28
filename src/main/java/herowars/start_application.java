package herowars;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class start_application extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        try {

            AudioSingleton.getInstance().init("src/main/resources/music/musik.wav");
            AudioSingleton.getInstance().setVolumeToDefault(); //Standardlautstaerke auf 25%
            Thread thread= new Thread(AudioSingleton.getInstance());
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