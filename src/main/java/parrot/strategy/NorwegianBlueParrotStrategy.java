package parrot.strategy;

import parrot.Parrot;
import parrot.contract.ParrotStrategy;

public class NorwegianBlueParrotStrategy extends BaseParrotStrategy implements ParrotStrategy {
    @Override
    public double getSpeed(Parrot parrot) {
        return parrot.isNailed() ? 0 : Math.min(24.0, parrot.getVoltage() * getBaseSpeed());
    }

    @Override
    public String getCry(Parrot parrot) {
        return parrot.getVoltage() > 0 ? "Bzzzzzz" : "...";
    }
}
