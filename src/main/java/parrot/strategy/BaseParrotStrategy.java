package parrot.strategy;

import parrot.contract.ParrotStrategy;

public abstract class BaseParrotStrategy implements ParrotStrategy {
    double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }

    protected double getBaseSpeed() {
        return 12.0;
    }
}
