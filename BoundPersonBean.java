import java.beans.*;

public class BoundPersonBean {

    private String name;
    private PropertyChangeSupport support;

    public BoundPersonBean() {
        support = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) {
        support.addPropertyChangeListener(l);
    }

    public void setName(String newName) {
        String old = this.name;
        this.name = newName;
        support.firePropertyChange("name", old, newName);
    }

    public String getName() { return name; }
}
