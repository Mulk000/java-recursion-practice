import java.util.List;
import java.util.ArrayList;

class Component {
    private String id;
    private boolean enabled = true;
    private List<Component> children = new ArrayList<>();

    public Component(String id) {
        this.id = id;
    }

    public void add(Component component) {
        children.add(component);
    }


    public List<Component> getChildren() {
        return children;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        System.out.println("Component " + id + " set to " + (enabled ? "enabled" : "disabled"));
    }

    public static void main(String[] args) {
        Component children1 = new Component("1234");

        Component children2 = new Component("4567");
        children1.add(children2);
        ComponentManager manager = new ComponentManager();
        manager.disableAll(children1);
    }
}

class ComponentManager {

    public static void disableAll(Component root) {
        root.setEnabled(false);
        for (Component child : root.getChildren()) {

            disableAll(child);
        }
    }
}


