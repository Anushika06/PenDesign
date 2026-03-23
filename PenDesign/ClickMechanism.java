package PenDesign;

public class ClickMechanism implements PenMechanism {

    @Override
    public void start() {
        System.out.println("Click: Tip out");
    }

    @Override
    public void close() {
        System.out.println("Click: Tip in");
    }
}
