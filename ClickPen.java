class ClickPen extends Pen {
    public ClickPen(String color, WritingStrategy strategy) {
        super(color, strategy);
    }

    @Override
    public void open() { System.out.println("Click! Nib is out."); setOpen(true); }

    @Override
    public void close() { System.out.println("Click! Nib is retracted."); setOpen(false); }

    @Override
    public void refill() { System.out.println("Clicking off back-press to replace refill."); }
}