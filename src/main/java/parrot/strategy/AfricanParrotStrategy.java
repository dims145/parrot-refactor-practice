package parrot.strategy;

import parrot.Parrot;
import parrot.contract.ParrotStrategy;

public class AfricanParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(Parrot parrot) {
        return Math.max(0, getBaseSpeed() - getLoadFactor() * parrot.getNumberOfCoconuts());
    }

    @Override
    public String getCry(Parrot parrot) {
        return "Sqaark!";
    }

    private double getLoadFactor() {
        return 9.0;
    }
}
