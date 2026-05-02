package parrot.strategy;

import parrot.contract.ParrotStrategy;

public class AfricanParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(double voltage, int numberOfCoconuts, boolean isNailed) {
        return Math.max(0, getBaseSpeed() - getLoadFactor() * numberOfCoconuts);
    }

    @Override
    public String getCry(double voltage) {
        return "Sqaark!";
    }

    private double getLoadFactor() {
        return 9.0;
    }
}
