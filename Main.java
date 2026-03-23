public class Main {
    public static void main(String[] args) {
        // Requirement: ("gel", "no-cap", "blue")
        Pen myPen = PenFactory.createPen("ball", "cap", "blue");

        myPen.open();
        myPen.write();
        myPen.close();
        myPen.refill();
    }
}