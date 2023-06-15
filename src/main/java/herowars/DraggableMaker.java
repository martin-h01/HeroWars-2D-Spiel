package herowars;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Node;
import javafx.util.Duration;

public class DraggableMaker{
    private static double mouseAnchorX;
    private static double mouseAnchorY;


    public void makeDraggable(Node node){

        node.setOnMousePressed(mouseEvent -> {
            mouseAnchorX = mouseEvent.getX();
            mouseAnchorY = mouseEvent.getY();

        });

        node.setOnMouseDragged(mouseEvent -> {
            node.setLayoutX(mouseEvent.getSceneX() - mouseAnchorX);
            node.setLayoutY(mouseEvent.getSceneY() - mouseAnchorY);
        });


/*
        // Reset character to former position
        node.setOnMouseReleased(event -> {
        node.setLayoutX(97.0);
        node.setLayoutY(320.0);});

*/


    }
}
