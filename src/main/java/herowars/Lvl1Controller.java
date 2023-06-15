package herowars;
import javafx.animation.PauseTransition;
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
    DraggableMaker draggableMaker = new DraggableMaker();

    private boolean isHovering = false;
    private double initialPositionX;
    private double initialPositionY;
    private static Logger log = LogManager.getLogger(Lvl1Controller.class);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        draggableMaker.makeDraggable(player_character);
        initialPositionX = player_character.getLayoutX();
        initialPositionY = player_character.getLayoutY();

        player_character.setOnMouseReleased(event -> {
            log.debug("Mouse Released");
            if (isHovering && character_opponent != null) {
                // Überprüfen, ob player_character sich in einem Radius von 15px von character_opponent befindet
                if (isPlayerCharacterNearOpponent(45)) {
                    character_opponent.setVisible(false);
                }
            }
            // Position des player_character zurücksetzen mit Verzögerung
            TranslateTransition transition = new TranslateTransition(Duration.seconds(0.5), player_character);
            transition.setToX(initialPositionX - player_character.getLayoutX());
            transition.setToY(initialPositionY - player_character.getLayoutY());
            transition.play();

        });

        player_character.setOnMouseEntered(event -> {
            isHovering = true;
            log.debug("Mouse Entered");
        });

        player_character.setOnMouseExited(event -> {
            isHovering = false;
            log.debug("Mouse exited");
        });
    }

    private boolean isPlayerCharacterNearOpponent(double radius) {
        double playerX = player_character.getLayoutX() + player_character.getTranslateX();
        double playerY = player_character.getLayoutY() + player_character.getTranslateY();
        double opponentX = character_opponent.getLayoutX() + character_opponent.getTranslateX();
        double opponentY = character_opponent.getLayoutY() + character_opponent.getTranslateY();

        double distanceX = Math.abs(playerX - opponentX);
        double distanceY = Math.abs(playerY - opponentY);

        return distanceX <= radius && distanceY <= radius;
    }
}