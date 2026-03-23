public class PenFactory {
    public static Pen createPen(String type, String mechanism, String color) {
        WritingStrategy strategy;
        
        // 1. Select Writing Strategy
        switch (type.toLowerCase()) {
            case "gel" -> strategy = new GelWritingStrategy();
            case "ball" -> strategy = new BallWritingStrategy();
            case "fountain" -> strategy = new FountainWritingStrategy();
            default -> throw new IllegalArgumentException("Unknown pen type: " + type);
        }

        // 2. Select Mechanism (Cap vs No-Cap)
        if (mechanism.equalsIgnoreCase("no-cap")) {
            return new ClickPen(color, strategy);
        } else {
            return new CapPen(color, strategy);
        }
    }
}