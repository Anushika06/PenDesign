package PenDesign;

abstract class Pen {

    protected Refill refill;
    protected PenMechanism mechanism;
    protected boolean isReady = false;

    public void start() {
        mechanism.start();
        isReady = true;
    }

    public void write(String text) {
        if (!isReady) {
            throw new RuntimeException("Pen is not started!");
        }

        int ink = getConsumptionRate();
        refill.consume(ink);

        System.out.println("Writing in " + refill.getColor() + ": " + text);
    }

    public void close() {
        mechanism.close();
        isReady = false;
    }

    public void changeRefill(Refill refill) {
        this.refill = refill;
    }

    protected abstract int getConsumptionRate();
}
