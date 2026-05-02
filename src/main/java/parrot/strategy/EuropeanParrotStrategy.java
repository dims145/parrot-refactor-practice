package parrot.strategy;

import parrot.Parrot;
import parrot.contract.ParrotStrategy;

public class EuropeanParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(Parrot parrot) {
        return getBaseSpeed();
    }

    @Override
    public String getCry(Parrot parrot) {
        return "Sqoork!";
    }
}
