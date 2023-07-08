package herowars;

import javafx.scene.Node;

public class DraggableMaker{
    private static double mouseAnchorX;
    private static double mouseAnchorY;

    //player_character mit der Maus bewegbar zu machen
    public void makeDraggable(Node node){

        node.setOnMousePressed(mouseEvent -> {
            mouseAnchorX = mouseEvent.getX();
            mouseAnchorY = mouseEvent.getY();

        });

        node.setOnMouseDragged(mouseEvent -> {

            node.setLayoutX(mouseEvent.getSceneX() - mouseAnchorX);
            node.setLayoutY(mouseEvent.getSceneY() - mouseAnchorY);

        });
    }
}
