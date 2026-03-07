package xyz.avi.scripttracks.ui;

import javafx.beans.property.SimpleStringProperty;
import xyz.avi.scripttracks.types.FaderList;

public class ScriptDataModel {
    private final SimpleStringProperty cue;
    private final SimpleStringProperty lineContents;
    private final SimpleStringProperty faders;

    public ScriptDataModel(String cue, String lineContents, FaderList faders) {
        this.cue = new SimpleStringProperty(cue);
        this.lineContents = new SimpleStringProperty(lineContents);
        this.faders = new SimpleStringProperty(faders.toString());
    }

    public SimpleStringProperty getCue() {
        return cue;
    }

    public SimpleStringProperty getLineContents() {
        return lineContents;
    }

    public SimpleStringProperty getFaders() {
        return faders;
    }
}
