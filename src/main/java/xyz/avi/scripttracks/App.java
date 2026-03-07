package xyz.avi.scripttracks;

import java.io.IOException;
import java.util.List;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.ScriptLine;
import xyz.avi.scripttracks.types.ScriptTable;

/**
 * JavaFX App
 */
public class App extends Application {
    public static ScriptTable appScriptTable;

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        setAppScriptTable(
            new ScriptTable(
                List.of( // TODO: Replace dummy data
                    new ScriptLine("1", "Test Line 1"),
                    new ScriptLine("2", "Test Line 2", new FaderList()),
                    new ScriptLine("3", "Test Line 3", FaderList.fromString("DUIDDIUD"))
                )
            )
        );

        scene = new Scene(loadFXML("editor"), 1280, 720);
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

}