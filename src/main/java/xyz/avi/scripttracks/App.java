package xyz.avi.scripttracks;

import java.io.File;
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import xyz.avi.scripttracks.types.ScriptTable;

/**
 * JavaFX App
 */
public class App extends Application {
    public static ScriptTable appScriptTable;
    public static File currentFile;

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        setAppScriptTable(new ScriptTable());

        scene = new Scene(loadFXML("TableView"), 1280, 720);
        stage.setScene(scene);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    

    public static ScriptTable getAppScriptTable() {
        return appScriptTable;
    }

    public static void setAppScriptTable(ScriptTable appScriptTable) {
        App.appScriptTable = appScriptTable;
    }

    public static File getCurrentFile() {
        return currentFile;
    }

    public static void setCurrentFile(File currentFile) {
        App.currentFile = currentFile;
    }


}