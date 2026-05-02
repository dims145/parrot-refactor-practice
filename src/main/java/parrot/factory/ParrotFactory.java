package parrot.factory;

import parrot.ParrotTypeEnum;
import parrot.contract.ParrotStrategy;
import parrot.strategy.EuropeanParrotStrategy;

public class ParrotFactory {
    public static ParrotStrategy createParrotStrategy(ParrotTypeEnum parrotType) {
        return switch (parrotType) {
            case ParrotTypeEnum.EUROPEAN -> new EuropeanParrotStrategy();
            case ParrotTypeEnum.AFRICAN -> throw new IllegalArgumentException("not implemented");
            case ParrotTypeEnum.NORWEGIAN_BLUE ->
                    throw new IllegalArgumentException("not implemented");
        };
    }
}
