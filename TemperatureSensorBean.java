import java.util.*;

public class TemperatureSensorBean {
    private int temp;
    private List<TemperatureListener> listeners = new ArrayList<>();

    public void addTemperatureListener(TemperatureListener t) {
        listeners.add(t);
    }

    public void setTemp(int t) {
        this.temp = t;
        TemperatureEvent e = new TemperatureEvent(this, t);

        for (TemperatureListener l : listeners) {
            l.temperatureChanged(e);
        }
    }
}
