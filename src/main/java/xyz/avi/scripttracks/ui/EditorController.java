package xyz.avi.scripttracks.ui;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.ScriptLine;

public class EditorController implements Initializable {

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        cueColumn.setCellValueFactory(new PropertyValueFactory<>("cue"));
        lineColumn.setCellValueFactory(new PropertyValueFactory<>("lineContents"));
        faderColumn.setCellValueFactory(new PropertyValueFactory<>("faders"));
        scriptTable.setItems(scriptList);

        lineColumn.maxWidthProperty().bind(scriptTable.widthProperty().multiply(0.8));
        lineColumn.prefWidthProperty().bind(scriptTable.widthProperty().multiply(0.8));
    }

    // -------- Menu --------

    // File
    @FXML
    private MenuItem menuFileOpen;
    @FXML
    public void openFile() { //TODO: impl
        System.out.println("Open File...");
    }

    @FXML
    private MenuItem menuFileSave;
    @FXML
    public void saveFile() {//TODO: impl
        System.out.println("Save File...");    
    }
    
    @FXML
    private MenuItem menuFileSaveAs;
    @FXML
    public void saveAsFile() {//TODO: impl
        System.out.println("Save File As...");    
    }

    // Edit    
    @FXML
    private MenuItem menuEditInsert;
    public void insertRow() {
        System.out.println("Insert");
    }

    @FXML
    private MenuItem menuEditDelete;
    public void deleteRow() {
        System.out.println("Delete");
    }

    // -------- Table --------

    @FXML private TableView<ScriptLine> scriptTable;
    @FXML private TableColumn<ScriptLine, String> cueColumn;
    @FXML private TableColumn<ScriptLine, String> lineColumn;
    @FXML private TableColumn<ScriptLine, FaderList> faderColumn;

    public ObservableList<ScriptLine> scriptList = FXCollections.observableArrayList( //TODO: Replace dummy data
        new ScriptLine("1", "Test Line 1"),
        new ScriptLine("2", "Test Line 2", new FaderList()),
        new ScriptLine("3", "Test Line 3", FaderList.fromString("DUIDDIUD"))
    );


    
}
