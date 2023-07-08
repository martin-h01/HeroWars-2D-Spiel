package herowars;

import javafx.animation.*;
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
import java.util.ResourceBundle;

public class Level1 extends PlayerAndOpponent implements Initializable {

    @FXML //IDs aller ImageViews aus der FXML level1
    protected ImageView player, opponent1, opponent2, opponent3, opponent4, opponent5, opponent6, opponent7, opponent8,
            opponent9, opponent10, opponent11, opponent12, opponent13, opponent14;

    @FXML //IDs aller Label aus der FXML level1
    protected Label playerHealthLabel, opp1Label, opp2Label, opp3Label, opp4Label, opp5Label, opp6Label, opp7Label, opp8Label,
            opp9Label, opp10Label, opp11Label, opp12Label, opp13Label, opp14Label;

    DraggableMaker draggableMaker = new DraggableMaker(); //ermöglicht das ziehen und platzieren des Hauptspielers

    private static Logger log = LogManager.getLogger(Level1.class);

    public void initialize() {
        draggableMaker.makeDraggable(player);
    } //die Klasse DraggableMaker dem player zuweisen

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        draggableMaker.makeDraggable(player); //fügt dem Player die Option zu gedraggt zu werden
        playerHealthLabel.setText(Integer.toString(playerhealth)); //Da Standart Datenformat des Labels ein String ist,
        opp1Label.setText(Integer.toString(opphealth1));           //mussten all diese in ein Int umgewandelt werden
        opp2Label.setText(Integer.toString(opphealth2));
        opp3Label.setText(Integer.toString(opphealth3));           //Int-Werte kommen aus der Parent-Class PlayerAndOpponent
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


        player.setOnMouseReleased(event -> { //Methode die definiert was genau beim Loslassen der Maus geschehen soll
            log.debug("Mouse Released");
            if (player.getBoundsInParent().intersects(opponent1.getBoundsInParent())) {
                //wenn der player (also das ImageView mit dem opponent1 ImageView interferiert, dann tue Folgendes:
                int playerHP = Integer.parseInt(playerHealthLabel.getText()); //Player health Label Wert in eine Int-Variable
                int opp1Health = Integer.parseInt(opp1Label.getText()); // Opponent health Label in eine Int-Variable

                if (playerHP > opp1Health) { //wenn der player mehr leben hat als der opponent, dann
                    playerHP += opp1Health; //player addiert sein Leben mit dem des geschlagenen Gegners
                    playerHealthLabel.setText(Integer.toString(playerHP)); //Aktualisiert den Lebenswert vom Player
                    opp1Label.setText("0"); //Sehr wichtig, da das Label nur unsichtbar wird und das darüber hovern
                    //trotz unsichtbarkeit die gleiche condition aufruft und das Leben, wenns nicht null wäre, addiert
                    opp1Label.setVisible(false); //Macht es unsichtbar
                    opponent1.setVisible(false); //Macht es unsichtbar
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                    //Letzte paar Zeilen führen ein anderes Bild aus, was für eine Sekunde hält, bevor der player wieder
                    //in seinen Startzustand zurückkehrt
                } else if (playerHP < opp1Health) { //wenn player weniger leben hat, dann zu die Scenen "defeatLvl1" aufrufen
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp2Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp3Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp4Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp5Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp6Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp7Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp8Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp9Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                } else if (playerHP < opp10Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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

                if (playerHP > opp11Health) {
                    playerHP += opp11Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp11Label.setText("0");
                    opp11Label.setVisible(false);
                    opponent11.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opp11Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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

                if (playerHP > opp12Health) {
                    playerHP += opp12Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp12Label.setText("0");
                    opp12Label.setVisible(false);
                    opponent12.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opp12Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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

                if (playerHP > opp13Health) {
                    playerHP += opp13Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp13Label.setText("0");
                    opp13Label.setVisible(false);
                    opponent13.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opp13Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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

                if (playerHP > opp14Health) {
                    playerHP += opp14Health;
                    playerHealthLabel.setText(Integer.toString(playerHP));
                    opp14Label.setText("0");
                    opp14Label.setVisible(false);
                    opponent14.setVisible(false);
                    log.debug("Opponent gelöscht");
                    player.setImage(new Image(getClass().getResource("/images/player_character.gif").toString()));
                    PauseTransition wait = new PauseTransition(Duration.seconds(1));
                    wait.setOnFinished((e) -> player.setImage(new Image(getClass().getResource("/images/main_character.png").toString())));
                    wait.play();
                } else if (playerHP < opp14Health) {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/defeatLvl1.fxml"));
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
                    && !opponent13.isVisible() && !opponent14.isVisible())
            {
                //wenn alle Label unsichtbar sind, dann heißt es, dass keine Opponents mehr übrig sind und der Spieler entsprechend gewonnen hat
                //daher wird dann zur nächsten scene geswitcht "victoryLvl1"
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/victory1.fxml"));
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

            Duration delay = Duration.seconds(1); //Lässt den Player noch für eine Sekunde über den Gegner, falls geschlagen
            Duration duration = Duration.seconds(.5); //Player braucht 0,5 sekunden um an seine Startposition zurück zu kommen

            KeyValue keyValueX = new KeyValue(player.layoutXProperty(), targetX); // bringt Player an diese X Koordinate zurück
            KeyValue keyValueY = new KeyValue(player.layoutYProperty(), targetY); // bringt Player an diese Y Koordinate zurück
            KeyFrame keyFrame = new KeyFrame(duration, keyValueX, keyValueY); //Alle nötigen Variabeln werden in eine gepackt

            Timeline timeline = new Timeline(keyFrame); // die variable davor wird aufgerufen
            timeline.setDelay(delay); //setzt den delay von einer Sekunde
            timeline.play(); //Animation wird gestartet
        });
    }
}
