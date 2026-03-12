module xyz.avi.scripttracks {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    requires java.xml;

    
    opens xyz.avi.scripttracks to javafx.fxml;
    opens xyz.avi.scripttracks.ui to javafx.fxml;

    exports xyz.avi.scripttracks;
    exports xyz.avi.scripttracks.ui;
    exports xyz.avi.scripttracks.types;
}
