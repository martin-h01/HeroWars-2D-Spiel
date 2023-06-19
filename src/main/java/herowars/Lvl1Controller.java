package herowars;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.URL;
import java.util.ResourceBundle;

public class Lvl1Controller implements Initializable {

    @FXML
    private ImageView player_character; // Stickman Character
    @FXML
    protected ImageView character_opponent;
    @FXML
    private ImageView character_opponent1;
    @FXML
    private ImageView character_opponent2;
    @FXML
    private ImageView character_opponent3;
    @FXML
    private ImageView character_opponent4;
    @FXML
    private ImageView character_opponent5;
    @FXML
    private ImageView character_opponent6;
    @FXML
    private ImageView character_opponent7;
    @FXML
    private ImageView opponent1;
    @FXML
    private ImageView opponent2;
    @FXML
    private ImageView opponent3;
    @FXML
    private ImageView opponent4;
    @FXML
    private ImageView opponent5;
    @FXML
    private ImageView opponent6;

    DraggableMaker draggableMaker = new DraggableMaker();


    private static Logger log = LogManager.getLogger(Lvl1Controller.class);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        draggableMaker.makeDraggable(player_character);



    }


}