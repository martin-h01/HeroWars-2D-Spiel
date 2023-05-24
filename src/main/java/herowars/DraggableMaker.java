package herowars;

import javafx.scene.Node;

public class DraggableMaker {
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



        /* Reset character to former position
        node.setOnMouseReleased(event -> {
        node.setLayoutX(97.0);
        node.setLayoutY(320.0);});
       */



    }
}
