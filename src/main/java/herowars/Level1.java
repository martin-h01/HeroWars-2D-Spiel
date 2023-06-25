package herowars;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Level1 extends PlayerAndOpponent implements Initializable {

    private Stage stage;
    private Scene scene;
    private Parent root;
    @FXML
    protected ImageView player, opponent1, opponent2, opponent3, opponent4, opponent5, opponent6, opponent7, opponent8,
            opponent9, opponent10, opponent11, opponent12, opponent13, opponent14;
    @FXML
    protected Label playerHealthLabel, opp1Label, opp2Label, opp3Label, opp4Label, opp5Label, opp6Label, opp7Label, opp8Label,
            opp9Label, opp10Label, opp11Label, opp12Label, opp13Label, opp14Label;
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
        opp11Label.setText(Integer.toString(opphealth11));
        opp12Label.setText(Integer.toString(opphealth12));
        opp13Label.setText(Integer.toString(opphealth13));
        opp14Label.setText(Integer.toString(opphealth14));


        player.setOnMouseReleased(event -> {
            log.debug("Mouse Released");
            if (player.getBoundsInParent().intersects(opponent1.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText()); //Player health Label Wert in ein Int
                int opp1Health = Integer.parseInt(opp1Label.getText()); // Opponent health Label in ein Int

                if (playerHealthLabel.isVisible() && playerHP > opp1Health) {
                    playerHP += opp1Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp1Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp1Label.setVisible(false); //Macht es unsichtbar
                    opponent1.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp1Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp2Health) {
                    playerHP += opp2Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp2Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp2Label.setVisible(false); //Macht es unsichtbar
                    opponent2.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() && playerHP < opp2Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp3Health) {
                    playerHP += opp3Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp3Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp3Label.setVisible(false); //Macht es unsichtbar
                    opponent3.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp3Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp4Health) {
                    playerHP += opp4Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp4Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp4Label.setVisible(false); //Macht es unsichtbar
                    opponent4.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp4Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp5Health) {
                    playerHP += opp5Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp5Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp5Label.setVisible(false); //Macht es unsichtbar
                    opponent5.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp5Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp6Health) {
                    playerHP += opp6Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp6Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp6Label.setVisible(false); //Macht es unsichtbar
                    opponent6.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp6Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent7.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp7Health = Integer.parseInt(opp7Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp7Health) {
                    playerHP += opp7Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp7Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp7Label.setVisible(false); //Macht es unsichtbar
                    opponent7.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp7Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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

                if (playerHealthLabel.isVisible() && playerHP > opp8Health) {
                    playerHP += opp8Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp8Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp8Label.setVisible(false); //Macht es unsichtbar
                    opponent8.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp8Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent9.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp9Health = Integer.parseInt(opp9Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp9Health) {
                    playerHP += opp9Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp9Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp9Label.setVisible(false); //Macht es unsichtbar
                    opponent9.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp9Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent10.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp10Health = Integer.parseInt(opp10Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp10Health) {
                    playerHP += opp10Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp10Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp10Label.setVisible(false); //Macht es unsichtbar
                    opponent10.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp10Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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
                int opp11Health = Integer.parseInt(opp11Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp11Health) {
                    playerHP += opp11Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp11Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp11Label.setVisible(false); //Macht es unsichtbar
                    opponent11.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp11Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent12.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp12Health = Integer.parseInt(opp12Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp12Health) {
                    playerHP += opp12Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp12Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp12Label.setVisible(false); //Macht es unsichtbar
                    opponent12.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp12Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent13.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp13Health = Integer.parseInt(opp13Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp13Health) {
                    playerHP += opp13Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp13Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp13Label.setVisible(false); //Macht es unsichtbar
                    opponent13.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp13Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
                        Parent root = loader.load();
                        Scene scene = new Scene(root);
                        Stage stage = (Stage) player.getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (player.getBoundsInParent().intersects(opponent14.getBoundsInParent())) {

                int playerHP = Integer.parseInt(playerHealthLabel.getText());
                int opp14Health = Integer.parseInt(opp14Label.getText());

                if (playerHealthLabel.isVisible() && playerHP > opp14Health) {
                    playerHP += opp14Health; //playerHealth = playerHealth + opp1Health
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Wert vom Player Health Label
                    opp14Label.setText("0"); //Setzt das Opponent Label auf 0
                    opp14Label.setVisible(false); //Macht es unsichtbar
                    opponent14.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHealthLabel.isVisible() || playerHP < opp14Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeat.fxml"));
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
                    && !opponent9.isVisible() && !opponent10.isVisible() && !opponent11.isVisible() && !opponent12.isVisible()
                    && !opponent13.isVisible() && !opponent14.isVisible()) {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/victory.fxml"));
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

            Duration delay = Duration.seconds(1); // Delay of 0.2 seconds
            Duration duration = Duration.seconds(.5);

            KeyValue keyValueX = new KeyValue(player.layoutXProperty(), targetX);
            KeyValue keyValueY = new KeyValue(player.layoutYProperty(), targetY);
            KeyFrame keyFrame = new KeyFrame(duration, keyValueX, keyValueY);

            Timeline timeline = new Timeline(keyFrame);
            timeline.setDelay(delay); // Set the delay before starting the animation
            timeline.play();
        });
    }
}
