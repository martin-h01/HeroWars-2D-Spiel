package herowars;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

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

    public static void main(String[] args) {
        Player player = new Player(100);
        Opponent opponent = new Opponent(50);

        // Der Character attackiert den Gegner
        player.attack(opponent);

        // Überprüfen des aktualisierten Lebens des Helden
        System.out.println("Character Life: " + player.getLife());
    }
}

