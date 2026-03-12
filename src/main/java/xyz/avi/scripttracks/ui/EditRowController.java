package xyz.avi.scripttracks.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import xyz.avi.scripttracks.types.FaderState;
import xyz.avi.scripttracks.types.IModalController;
import xyz.avi.scripttracks.types.ScriptLine;

public class EditRowController implements IModalController<ScriptLine> {
    private ScriptLine currLine;

    @Override
    public void init() {
        cueTextbox.setText(currLine.getCue());
        lineTextbox.setText(currLine.getLineContents());
        initDropdowns();
    }

    @Override
    public void setModalItem(ScriptLine line) {
        System.out.println(line);
        this.currLine = line;
    }

    @Override
    public ScriptLine getModalItem() {
        return this.currLine;
    }


    @FXML
    private TextField cueTextbox;
    @FXML
    private TextArea lineTextbox;

    @FXML
    private ChoiceBox<FaderState> faderDropdown1;
    @FXML
    private ChoiceBox<FaderState> faderDropdown2;
    @FXML
    private ChoiceBox<FaderState> faderDropdown3;
    @FXML
    private ChoiceBox<FaderState> faderDropdown4;
    @FXML
    private ChoiceBox<FaderState> faderDropdown5;
    @FXML
    private ChoiceBox<FaderState> faderDropdown6;
    @FXML
    private ChoiceBox<FaderState> faderDropdown7;
    @FXML
    private ChoiceBox<FaderState> faderDropdown8;

    private void initDropdowns() {
        faderDropdown1.getItems().addAll(FaderState.values());
        faderDropdown2.getItems().addAll(FaderState.values());
        faderDropdown3.getItems().addAll(FaderState.values());
        faderDropdown4.getItems().addAll(FaderState.values());
        faderDropdown5.getItems().addAll(FaderState.values());
        faderDropdown6.getItems().addAll(FaderState.values());
        faderDropdown7.getItems().addAll(FaderState.values());
        faderDropdown8.getItems().addAll(FaderState.values());
    }
    
    @FXML
    private Button submitButton;

    @FXML
    public void submit() {
        System.out.println("Submit");

        //TODO: update item from fields

        Stage stage = (Stage) submitButton.getScene().getWindow();
        stage.close();
    }
}
