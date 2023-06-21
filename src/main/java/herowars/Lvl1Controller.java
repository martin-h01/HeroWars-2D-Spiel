package herowars;

import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class Lvl1Controller implements Initializable {

    private static Logger log = LogManager.getLogger(Lvl1Controller.class);
    DraggableMaker draggableMaker = new DraggableMaker();
    private List<ImageView> character_opponents;
    private boolean isHovering = false;

    @FXML
    private ImageView player_character; //Draggable Character
    @FXML
    protected ImageView character_opponent0;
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

    int currentFrame = 0;
    AnimationTimer FrameRate = new AnimationTimer() {
        @Override
        public void handle(long l) {
            currentFrame++;
            if (currentFrame == 70){
                player_character.setImage(new Image(getClass().getResource("/images/main_character.png").toString()));
                currentFrame = 0;
                this.stop();
            }
        }
    };

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        draggableMaker.makeDraggable(player_character);

        character_opponents = new ArrayList<>();
        character_opponents.add(character_opponent0);
        character_opponents.add(character_opponent1);
        character_opponents.add(character_opponent2);
        character_opponents.add(character_opponent3);
        character_opponents.add(character_opponent4);
        character_opponents.add(character_opponent5);
        character_opponents.add(character_opponent6);
        character_opponents.add(character_opponent7);
        character_opponents.add(opponent1);
        character_opponents.add(opponent2);
        character_opponents.add(opponent3);
        character_opponents.add(opponent4);
        character_opponents.add(opponent5);
        character_opponents.add(opponent6);

        /***********************************************************************************************************************************************************/

        player_character.setOnMouseReleased(event -> {
            log.debug("Mouse Released");
            if (isHovering) {
                for (ImageView opponent : character_opponents) {
                    // Überprüfen, ob player_character sich in einem Radius von 45px von einem opponent befindet
                    if (isPlayerCharacterNearOpponent(opponent, 45)) {
                        opponent.setVisible(false);
                        player_character.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                        log.debug("Opponent gelöscht");
                    }
                }

            }

            // Position des player_character zurücksetzen mit Verzögerung
           FrameRate.start();
            resetPlayerCharacterPosition();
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

    private boolean isPlayerCharacterNearOpponent(ImageView opponent, double radius) {
        double playerX = player_character.getLayoutX() + player_character.getTranslateX();
        double playerY = player_character.getLayoutY() + player_character.getTranslateY();
        double opponentX = opponent.getLayoutX() + opponent.getTranslateX();
        double opponentY = opponent.getLayoutY() + opponent.getTranslateY();

        double distanceX = Math.abs(playerX - opponentX);
        double distanceY = Math.abs(playerY - opponentY);

        return distanceX <= radius && distanceY <= radius;

    }

    private void resetPlayerCharacterPosition() {
        double targetX = 13;
        double targetY = 364;

        Duration delay = Duration.seconds(1.0); // Delay of 0.2 seconds
        Duration duration = Duration.seconds(0.5);

        KeyValue keyValueX = new KeyValue(player_character.layoutXProperty(), targetX);
        KeyValue keyValueY = new KeyValue(player_character.layoutYProperty(), targetY);
        KeyFrame keyFrame = new KeyFrame(duration, keyValueX, keyValueY);

        Timeline timeline = new Timeline(keyFrame);
        timeline.setDelay(delay); // Set the delay before starting the animation
        timeline.play();
    }






}