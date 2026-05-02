package parrot.strategy;

import parrot.contract.ParrotStrategy;

public abstract class BaseParrotStrategy implements ParrotStrategy {
    protected double getBaseSpeed() {
        return 12.0;
    }
}
