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
        return temp(this);
    }

    private double temp(Parrot parrot) {
        return switch (type) {
            case EUROPEAN -> ParrotFactory.createParrotStrategy(type).getSpeed(this);
            case AFRICAN -> getASpeed(parrot.numberOfCoconuts);
            case NORWEGIAN_BLUE -> getNBSpeed(parrot.isNailed, parrot.voltage);
        };
    }

    private double getNBSpeed(boolean isNailed, double voltage) {
        return isNailed ? 0 : getBaseSpeed(voltage);
    }

    private double getASpeed(int numberOfCoconuts) {
        return Math.max(0, getBaseSpeed() - getLoadFactor() * numberOfCoconuts);
    }

    private double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }

    private double getLoadFactor() {
        return 9.0;
    }

    private double getBaseSpeed() {
        return 12.0;
    }

    public String getCry() {
        return switch (type) {
            case EUROPEAN -> ParrotFactory.createParrotStrategy(type).getCry(this);
            case AFRICAN -> "Sqaark!";
            case NORWEGIAN_BLUE -> getNBCry(this);
        };
    }

    private String getNBCry(Parrot parrot) {
        return parrot.voltage > 0 ? "Bzzzzzz" : "...";
    }
}
