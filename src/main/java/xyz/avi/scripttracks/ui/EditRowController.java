package xyz.avi.scripttracks.ui;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import xyz.avi.scripttracks.types.IModalController;
import xyz.avi.scripttracks.types.ScriptLine;

public class EditRowController implements IModalController<ScriptLine> {
    private ScriptLine currLine;

    @Override
    public void init() {
        cueTextbox.setText(currLine.getCue());
        lineTextbox.setText(currLine.getLineContents());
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
    private ChoiceBox faderDropdown1;
    @FXML
    private ChoiceBox faderDropdown2;
    @FXML
    private ChoiceBox faderDropdown3;
    @FXML
    private ChoiceBox faderDropdown4;
    @FXML
    private ChoiceBox faderDropdown5;
    @FXML
    private ChoiceBox faderDropdown6;
    @FXML
    private ChoiceBox faderDropdown7;
    @FXML
    private ChoiceBox faderDropdown8;
    
}
