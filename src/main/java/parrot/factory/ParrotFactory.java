package parrot.factory;

import parrot.ParrotTypeEnum;
import parrot.contract.ParrotStrategy;
import parrot.strategy.EuropeanParrotStrategy;

public class ParrotFactory {
    public static ParrotStrategy createParrotStrategy(ParrotTypeEnum parrotType) {
        if (ParrotTypeEnum.EUROPEAN.equals(parrotType)) {
            return new EuropeanParrotStrategy();
        }

        throw new IllegalArgumentException("Not implemented yet");
    }
}
