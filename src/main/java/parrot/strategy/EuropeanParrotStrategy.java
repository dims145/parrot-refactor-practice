package parrot.strategy;

import parrot.contract.ParrotStrategy;

public class EuropeanParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(double voltage, int numberOfCoconuts, boolean isNailed) {
        return getBaseSpeed();
    }

    @Override
    public String getCry(double voltage) {
        return "Sqoork!";
    }
}
