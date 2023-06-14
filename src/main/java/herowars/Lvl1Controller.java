package herowars;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Lvl1Controller implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    protected ImageView player_character; //Stickman Character
    DraggableMaker draggableMaker = new DraggableMaker();

    protected Rectangle o1;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        draggableMaker.makeDraggable(player_character);
    }
}
