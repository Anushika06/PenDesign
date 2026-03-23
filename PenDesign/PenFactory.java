package PenDesign;

public class PenFactory {

    public static Pen createPen(
            PenType type,
            MechanismType mechType,
            String color
    ) {

        //Strategy
        PenMechanism mechanism;
        if (mechType == MechanismType.CLICK) {
            mechanism = new ClickMechanism();
        } else {
            mechanism = new CapMechanism();
        }

        // Refill creation
        Refill refill = new Refill(color, 100);

        // Pen creation
        Pen pen;
        switch (type) {
            case BALL:
                pen = new BallPen();
                break;
            case GEL:
                pen = new GelPen();
                break;
            default:
                throw new IllegalArgumentException("Invalid pen type");
        }

        pen.mechanism = mechanism;
        pen.refill = refill;

        return pen;
    }
}