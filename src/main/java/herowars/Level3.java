package herowars;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class Level3 extends PlayerAndOpponent implements Initializable {
    Random r = new Random();
    protected int playerhealth = 600+r.nextInt(399);
    protected int opphealth1 =  300+r.nextInt(299);
    protected int opphealth2 =  500+r.nextInt(500);
    protected int opphealth3 =  200+r.nextInt(100);
    protected int opphealth4 =  1000+r.nextInt(400);
    protected int opphealth5 =  3000+r.nextInt(1000);
    protected int opphealth6 =  2400+r.nextInt(900);
    protected int opphealth7 =  7000+r.nextInt(3000);
    protected int opphealth8 =  6000+r.nextInt(1000);
    protected int opphealth9 =  10000+r.nextInt(10000);
    protected int opphealth10 =  27000+r.nextInt(8000);
    @FXML
    protected ImageView player, opponent1, opponent2, opponent3, opponent4, opponent5,opponent6, opponent7, opponent8
            ,opponent9 ,opponent10;
    @FXML
    protected Label playerHealthLabel, opp1Label, opp2Label, opp3Label, opp4Label, opp5Label,opp6Label, opp7Label,
            opp8Label, opp9Label, opp10Label;

    DraggableMaker draggableMaker = new DraggableMaker();

    private static Logger log = LogManager.getLogger(Level1.class);
    public void initialize() {
        draggableMaker.makeDraggable(player);
    }

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        draggableMaker.makeDraggable(player);
        playerHealthLabel.setText(Integer.toString(playerhealth));
        opp1Label.setText(Integer.toString(opphealth1));
        opp2Label.setText(Integer.toString(opphealth2));
        opp3Label.setText(Integer.toString(opphealth3));
        opp4Label.setText(Integer.toString(opphealth4));
        opp5Label.setText(Integer.toString(opphealth5));
        opp6Label.setText(Integer.toString(opphealth6));
        opp7Label.setText(Integer.toString(opphealth7));
        opp8Label.setText(Integer.toString(opphealth8));
        opp9Label.setText(Integer.toString(opphealth9));
        opp10Label.setText(Integer.toString(opphealth10));

        player.setOnMouseReleased(event ->
        {
            log.debug("Mouse Released");
            if (player.getBoundsInParent().intersects(opponent1.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp1Health = Integer.parseInt(opp1Label.getText());

                if (playerHP > opp1Health) {
                    playerHP += opp1Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp1Label.setText("0");
                    opp1Label.setVisible(false);
                    opponent1.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth1) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent2.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp2Health = Integer.parseInt(opp2Label.getText());

                if (playerHP > opp2Health) {
                    playerHP += opp2Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp2Label.setText("0");
                    opp2Label.setVisible(false);
                    opponent2.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth2) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent3.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp3Health = Integer.parseInt(opp3Label.getText());

                if (playerHP > opp3Health) {
                    playerHP += opp3Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp3Label.setText("0");
                    opp3Label.setVisible(false);
                    opponent3.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth3) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent4.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp4Health = Integer.parseInt(opp4Label.getText());

                if (playerHP > opp4Health) {
                    playerHP += opp4Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp4Label.setText("0");
                    opp4Label.setVisible(false);
                    opponent4.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth4) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent5.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp5Health = Integer.parseInt(opp5Label.getText());

                if (playerHP > opp5Health) {
                    playerHP += opp5Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp5Label.setText("0");
                    opp5Label.setVisible(false);
                    opponent5.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth5) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent6.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp6Health = Integer.parseInt(opp6Label.getText());

                if (playerHP > opp6Health) {
                    playerHP += opp6Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp6Label.setText("0");
                    opp6Label.setVisible(false);
                    opponent6.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth6) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            else if (player.getBoundsInParent().intersects(opponent7.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp7Health = Integer.parseInt(opp7Label.getText());

                if (playerHP > opp7Health) {
                    playerHP += opp7Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp7Label.setText("0");
                    opp7Label.setVisible(false);
                    opponent7.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth7) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent8.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp8Health = Integer.parseInt(opp8Label.getText());

                if (playerHP > opp8Health) {
                    playerHP += opp8Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp8Label.setText("0");
                    opp8Label.setVisible(false);
                    opponent8.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth8) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            else if (player.getBoundsInParent().intersects(opponent9.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp9Health = Integer.parseInt(opp9Label.getText());
                if (playerHP > opp9Health) {
                    playerHP += opp9Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp9Label.setText("0");
                    opp9Label.setVisible(false);
                    opponent9.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth9) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            else if (player.getBoundsInParent().intersects(opponent10.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp10Health = Integer.parseInt(opp10Label.getText());
                if (playerHP > opp10Health) {
                    playerHP += opp10Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp10Label.setText("0");
                    opp10Label.setVisible(false);
                    opponent10.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth10) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl3.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (!opponent1.isVisible() && !opponent2.isVisible() && !opponent3.isVisible() && !opponent4.isVisible()
                    && !opponent5.isVisible() && !opponent6.isVisible() && !opponent7.isVisible() && !opponent8.isVisible()
                    && !opponent9.isVisible() && !opponent10.isVisible())
            {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/victory3.fxml"));
                    Parent root = loader.load();
                    Scene scene = new Scene(root);
                    Stage stage = (Stage) player.getScene().getWindow();
                    stage.setScene(scene);
                    stage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            double targetX = 20;
            double targetY = 370;

            Duration delay = Duration.seconds(1);
            Duration duration = Duration.seconds(.5);

            KeyValue keyValueX = new KeyValue(player.layoutXProperty(), targetX);
            KeyValue keyValueY = new KeyValue(player.layoutYProperty(), targetY);
            KeyFrame keyFrame = new KeyFrame(duration, keyValueX, keyValueY);

            Timeline timeline = new Timeline(keyFrame);
            timeline.setDelay(delay);
            timeline.play();
        });
    }
}
