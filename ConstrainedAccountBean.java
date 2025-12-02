import java.beans.*;

public class ConstrainedAccountBean {

    private double balance;
    private VetoableChangeSupport vcs;

    public ConstrainedAccountBean() {
        vcs = new VetoableChangeSupport(this);
    }

    public void addVetoableChangeListener(VetoableChangeListener l) {
        vcs.addVetoableChangeListener(l);
    }

    public double getBalance() { return balance; }

    public void setBalance(double newBal) throws PropertyVetoException {
        double oldBal = this.balance;

        vcs.fireVetoableChange("balance", oldBal, newBal);

        this.balance = newBal;
    }
}
