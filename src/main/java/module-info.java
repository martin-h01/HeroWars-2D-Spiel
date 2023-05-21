module gui {
    // alte requires
    /*requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.logging.log4j;
    requires javafx.base;

    opens org.example to javafx.fxml;
    exports org.example;
    exports herowars; */

    //neue requires
    requires javafx.controls;
    requires javafx.fxml;

    requires org.apache.logging.log4j;
    requires java.desktop;
    requires javafx.base;
    requires javafx.media;

    opens herowars to javafx.fxml;
    exports org.example;
    exports herowars;
}
