package xyz.avi.scripttracks.types;

import java.util.ArrayList;
import java.util.Collection;

public class ScriptTable extends ArrayList<ScriptLine> {
    public ScriptTable() {
        super();
    }

    public ScriptTable(int initialCapacity) {
        super(initialCapacity);
    }

    public ScriptTable(Collection<? extends ScriptLine> c) {
        super(c);
    }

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
