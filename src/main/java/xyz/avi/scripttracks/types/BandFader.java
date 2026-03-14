package xyz.avi.scripttracks.types;

public class BandFader {
    private double volume;

    public static final double MUTE = Double.MIN_VALUE;
    public static final double ZERO = 0.0;
    public static final double BUMP_ON = 3.0;
    public static final double BUMP_OFF = -3.0;

    public BandFader() {
        this.volume = Double.MIN_VALUE;
    }

    public BandFader(double volume) {
        this.volume = volume;
    }


    public void setRelVolume(double volume) {
        this.volume += volume;
    }

    @Override
    public String toString() {
        if (this.volume == MUTE) {
            return "MUTE";
        }
        return String.valueOf(this.volume);
    }


    
    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

}
