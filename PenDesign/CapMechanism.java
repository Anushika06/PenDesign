package PenDesign;

public class CapMechanism implements PenMechanism {

    @Override
    public void start() {
        System.out.println("Cap removed");
    }

    @Override
    public void close() {
        System.out.println("Cap closed");
    }
}
