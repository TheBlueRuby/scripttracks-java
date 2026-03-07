package xyz.avi.scripttracks.types;

public class ScriptLine {
    private String cue;
    private String lineContents;
    private FaderList faders;

    public ScriptLine() {
        this.cue = "";
        this.lineContents = "";
        this.faders = new FaderList();
    }

    public ScriptLine(String cue) {
        this.cue = cue;
        this.lineContents = "";
        this.faders = new FaderList();
    }

    public ScriptLine(String cue, String lineContents) {
        this.cue = cue;
        this.lineContents = lineContents;
        this.faders = new FaderList();
    }

    public ScriptLine(String cue, String lineContents, FaderList faders) {
        this.cue = cue;
        this.lineContents = lineContents;
        this.faders = faders;
    }

    public ScriptLine(String cue, String lineContents, String faderString) {
        this.cue = cue;
        this.lineContents = lineContents;
        this.faders = FaderList.fromString(faderString);
    }

    public String logString() {
        StringBuilder outString = new StringBuilder();
        outString.append("Cue: ").append(cue).append("\n");
        outString.append("Line Contents: ").append(lineContents).append("\n");
        outString.append("Faders: ").append(faders.toString()).append("\n");

        return outString.toString();
    }

    @Override
    public String toString() {
        StringBuilder outString = new StringBuilder();
        outString.append("Cue: ").append(cue).append(", ");
        outString.append("Line Contents: ").append(lineContents).append(", ");
        outString.append("Faders: ").append(faders.toString());

        return outString.toString();
    }


    public String getLineContents() {
        return lineContents;
    }

    public void setLineContents(String lineContents) {
        this.lineContents = lineContents;
    }

    public String getCue() {
        return cue;
    }

    public void setCue(String cue) {
        this.cue = cue;
    }

    public FaderList getFaders() {
        return faders;
    }

    public void setFaders(FaderList faders) {
        this.faders = faders;
    }
}
