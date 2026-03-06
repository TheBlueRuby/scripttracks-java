package xyz.avi.scripttracks.types;

import java.util.Arrays;

public class FaderList {
    private FaderState[] faders = new FaderState[8];

    public FaderList() {
        Arrays.fill(faders, FaderState.IDLE);
    }

    public String logString() {
        StringBuilder outString = new StringBuilder("Faders: ");
        for (FaderState state : faders) {
            switch (state) {
                case FaderState.IDLE -> outString.append("I");
                case FaderState.MOVE_UP -> outString.append("U");
                case FaderState.MOVE_DOWN -> outString.append("D");
                default -> throw new AssertionError();
            }
        }
        return outString.toString();
    }

    public FaderState[] getFaders() {
        return faders;
    }

    public void setFaders(FaderState[] faders) {
        this.faders = faders;
    }
}