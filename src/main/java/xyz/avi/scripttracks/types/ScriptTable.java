package xyz.avi.scripttracks.types;

import java.util.ArrayList;

public class ScriptTable extends ArrayList<ScriptLine> {
    @Override
    public String toString() {
        String output = "[\n";
        for (ScriptLine line : this) {
            output += "  " + line.toString() + ",\n";
        }
        output += "]";
        return output;
    }
}
