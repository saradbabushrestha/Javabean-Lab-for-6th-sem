import java.beans.*;

public class TestAllBeans {
    public static void main(String[] args) throws Exception {

        System.out.println("=== Simple Bean Test ===");
        StudentBean s = new StudentBean();
        s.setName("Ram");
        s.setAge(22);
        System.out.println(s.getName() + " - " + s.getAge());

        System.out.println("\n=== BeanInfo Test ===");
        BeanInfo info = Introspector.getBeanInfo(StudentBean.class);
        for (PropertyDescriptor p : info.getPropertyDescriptors()) {
            System.out.println(p.getName() + " : " + p.getShortDescription());
        }

        System.out.println("\n=== Bound Property Test ===");
        BoundPersonBean bp = new BoundPersonBean();
        bp.addPropertyChangeListener(e -> {
            System.out.println("Old: " + e.getOldValue());
            System.out.println("New: " + e.getNewValue());
        });
        bp.setName("Hari");
        bp.setName("Shyam");

        System.out.println("\n=== Constrained Property Test ===");
        ConstrainedAccountBean acc = new ConstrainedAccountBean();
        acc.addVetoableChangeListener(e -> {
            if ((double)e.getNewValue() < 0)
                throw new PropertyVetoException("Negative balance not allowed!", e);
        });

        try {
            acc.setBalance(500);
            acc.setBalance(-200);
        } catch (Exception e) {
            System.out.println("Veto: " + e.getMessage());
        }

        System.out.println("\n=== Custom Event Test ===");
        TemperatureSensorBean ts = new TemperatureSensorBean();
        ts.addTemperatureListener(ev -> {
            System.out.println("Temperature changed: " + ev.getTemperature());
        });

        ts.setTemp(40);
        ts.setTemp(60);

        System.out.println("\n=== Persistence Test ===");
        BeanPersistence.save(s, "student.dat");
        StudentBean loaded = (StudentBean) BeanPersistence.load("student.dat");
        System.out.println("Loaded Name: " + loaded.getName());
    }
}
