package parrot.strategy;

import parrot.contract.ParrotStrategy;

public class EuropeanParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(double voltage, int numberOfCoconuts) {
        return getBaseSpeed();
    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }
}
