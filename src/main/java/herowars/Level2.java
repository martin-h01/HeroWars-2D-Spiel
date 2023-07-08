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

public class Level2 extends PlayerAndOpponent implements Initializable {

    Random r = new Random();
    protected int playerhealth = 65+r.nextInt(35);

    @FXML
    protected ImageView player, opponent1, opponent2, opponent3, opponent4, opponent5,opponent6, opponent7, opponent8
            ,opponent9 ,opponent10, opponent11;
    @FXML
    protected Label playerHealthLabel, opp1Label, opp2Label, opp3Label, opp4Label, opp5Label,opp6Label, opp7Label,
            opp8Label, opp9Label, opp10Label, opp11Label;
    DraggableMaker draggableMaker = new DraggableMaker();

    private static Logger log = LogManager.getLogger(Level1.class);

    public void initialize() {
        draggableMaker.makeDraggable(player);
    }
    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        draggableMaker.makeDraggable(player);
        playerHealthLabel.setText(Integer.toString(playerhealth));
        opp1Label.setText("8^2");
        opphealth1=64;
        opp2Label.setText("10*10");
        opphealth2 =100;
        opp3Label.setText("200-50");
        opphealth3 = 150;
        opp4Label.setText("15*20");
        opphealth4 = 300;
        opp5Label.setText("100*2+300");
        opphealth5 = 500;
        opp6Label.setText("(100*30)/2");
        opphealth6 = 1500;
        opp7Label.setText("10^3");
        opphealth7= 1000;
        opp8Label.setText("10000/10*3");
        opphealth8 = 3000;
        opp9Label.setText("5^5");
        opphealth9 = 3125;
        opp10Label.setText("(100+200+300)*6");
        opphealth10 = 6000;
        opp11Label.setText("20^3+2000");
        opphealth11 = 10000;

        player.setOnMouseReleased(event ->
        {
            log.debug("Mouse Released");
            if (player.getBoundsInParent().intersects(opponent1.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());

                if (playerHP > opphealth1) {
                    playerHP += opphealth1;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth2) {
                    playerHP += opphealth2;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth3) {
                    playerHP += opphealth3;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth4) {
                    playerHP += opphealth4;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth5) {
                    playerHP += opphealth5;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth6) {
                    playerHP += opphealth6;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth7) {
                    playerHP += opphealth7;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth8) {
                    playerHP += opphealth8;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth9) {
                    playerHP += opphealth9;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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

                if (playerHP > opphealth10) {
                    playerHP += opphealth10;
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
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent11.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());

                if (playerHP > opphealth11) {
                    playerHP += opphealth11;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp11Label.setText("0");
                    opp11Label.setVisible(false);
                    opponent11.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opphealth11) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl2.fxml"));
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
                    && !opponent9.isVisible() && !opponent10.isVisible() && !opponent11.isVisible())
            {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/victory2.fxml"));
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