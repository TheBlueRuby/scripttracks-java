package xyz.avi.scripttracks.ui;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;
import xyz.avi.scripttracks.App;
import xyz.avi.scripttracks.FileIO;
import xyz.avi.scripttracks.types.FaderList;
import xyz.avi.scripttracks.types.ScriptLine;
import xyz.avi.scripttracks.types.ScriptTable;

public class EditorController implements Initializable {
    @FXML
    private VBox root;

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
    public void openFile() {
        System.out.println("Open File...");

        Stage stage = (Stage) root.getScene().getWindow();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open ScriptTrack File");
        fileChooser.getExtensionFilters().addAll(
            new ExtensionFilter("ScriptTrack File", "*.xst"),
            new ExtensionFilter("XML File", "*.xml"),
            new ExtensionFilter("All Files", "*.*")
        );
        File chosenFile = fileChooser.showOpenDialog(stage);
        App.setCurrentFile(chosenFile);
        App.setAppScriptTable(FileIO.readFile(chosenFile.toPath()));
        refreshTable();
    }

    @FXML
    private MenuItem menuFileSave;

    @FXML
    public void saveFile() {// TODO: impl
        System.out.println("Save File...");
        if (App.getCurrentFile() == null) {
            saveFileAs();
            return;
        } else {
            FileIO.saveFile(App.getAppScriptTable(), App.getCurrentFile().toPath());
        }
    }

    @FXML
    private MenuItem menuFileSaveAs;

    @FXML
    public void saveFileAs() {// TODO: impl
        System.out.println("Save File As...");

        Stage stage = (Stage) root.getScene().getWindow();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save ScriptTrack File");
        fileChooser.getExtensionFilters().addAll(
            new ExtensionFilter("ScriptTrack File", "*.xst"),
            new ExtensionFilter("XML File", "*.xml"),
            new ExtensionFilter("All Files", "*.*")
        );
        fileChooser.setInitialFileName("New Script");
        File chosenFile = fileChooser.showSaveDialog(stage);
        FileIO.saveFile(App.getAppScriptTable(), chosenFile.toPath());
    }

    @FXML
    MenuItem menuFileClose;

    @FXML
    public void closeFile() {
        System.out.println("Close");
        App.setCurrentFile(null);
        App.setAppScriptTable(new ScriptTable());
        refreshTable();
    }

    // Edit
    @FXML
    private MenuItem menuEditInsert;

    @FXML
    public void insertRow() {
        System.out.println("Insert");
        ScriptTable appTable = App.getAppScriptTable();
        appTable.add(new ScriptLine());
        scriptTable.getSelectionModel().select(appTable.size(), lineColumn);
        editRow();

    }

    @FXML
    private MenuItem menuEditModify;
    @FXML
    public void editRow() {
        ScriptLine currItem = scriptTable.getSelectionModel().getSelectedItem();
        //TODO: show edit popup
        System.out.println("Editing: " + currItem);
        refreshTable();
    }

    @FXML
    private MenuItem menuEditDelete;

    @FXML
    public void deleteRow() {
        ScriptLine currItem = scriptTable.getSelectionModel().getSelectedItem();
        ScriptTable appTable = App.getAppScriptTable();
        //TODO: impl delete
        System.out.println("Deleting: " + currItem);
        refreshTable();
    }

    // View
    @FXML
    private MenuItem menuViewRefresh;

    @FXML
    public void refreshTable() {
        ScriptTable table = App.getAppScriptTable();
        System.out.println("Refresh " + table.toString());
        scriptList = FXCollections.observableArrayList(table);
        scriptTable.setItems(scriptList);
    }

    // -------- Toolbar --------
    @FXML
    private Button toolbarAdd;
    @FXML
    private Button toolbarEdit;
    @FXML
    private Button toolbarDelete;

    // -------- Table --------

    @FXML
    private TableView<ScriptLine> scriptTable;
    @FXML
    private TableColumn<ScriptLine, String> cueColumn;
    @FXML
    private TableColumn<ScriptLine, String> lineColumn;
    @FXML
    private TableColumn<ScriptLine, FaderList> faderColumn;

    public ObservableList<ScriptLine> scriptList = FXCollections.observableArrayList(App.getAppScriptTable());

}
