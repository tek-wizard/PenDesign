class CapPen extends Pen {
    public CapPen(String color, WritingStrategy strategy) {
        super(color, strategy);
    }

    @Override
    public void open() { System.out.println("Removing the cap."); setOpen(true); }

    @Override
    public void close() { System.out.println("Closing the cap."); setOpen(false); }

    @Override
    public void refill() { System.out.println("Unscrewing body to replace refill."); }
}