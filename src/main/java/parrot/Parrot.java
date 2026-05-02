package parrot;

import parrot.factory.ParrotFactory;

public class Parrot {
    private final ParrotTypeEnum type;
    private final int numberOfCoconuts;
    private final double voltage;
    private final boolean isNailed;

    public Parrot(ParrotTypeEnum type, int numberOfCoconuts, double voltage, boolean isNailed) {
        this.type = type;
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    public double getSpeed() {
        return switch (type) {
            case EUROPEAN, AFRICAN ->
                    ParrotFactory.createParrotStrategy(type).getSpeed(voltage, numberOfCoconuts);
            case NORWEGIAN_BLUE -> (isNailed) ? 0 : getBaseSpeed(voltage);
        };
    }

    public String getCry() {
        return switch (type) {
            case EUROPEAN, AFRICAN -> ParrotFactory.createParrotStrategy(type).getCry();
            case NORWEGIAN_BLUE -> voltage > 0 ? "Bzzzzzz" : "...";
        };
    }

    private double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }

    private double getBaseSpeed() {
        return 12.0;
    }
}
