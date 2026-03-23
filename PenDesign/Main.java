package PenDesign;

public class Main {
    public static void main(String[] args) {

        Pen pen = PenFactory.createPen(
                PenType.BALL,
                MechanismType.CLICK,
                "Blue"
        );

        pen.start();
        pen.write("Hello World");
        pen.close();

        pen.changeRefill(new Refill("Red", 50));

        pen.start();
        pen.write("New color writing");
        pen.close();
    }
}
