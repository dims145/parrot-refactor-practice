package parrot.strategy;

import parrot.contract.ParrotStrategy;

public class NorwegianBlueParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(double voltage, int numberOfCoconuts, boolean isNailed) {
        return (isNailed) ? 0 : getBaseSpeed(voltage);
    }

    @Override
    public String getCry(double voltage) {
        return voltage > 0 ? "Bzzzzzz" : "...";
    }
}
