package parrot.factory;

import parrot.ParrotTypeEnum;
import parrot.contract.ParrotStrategy;
import parrot.strategy.AfricanParrotStrategy;
import parrot.strategy.EuropeanParrotStrategy;
import parrot.strategy.NorwegianBlueParrotStrategy;

public class ParrotFactory {
    public static ParrotStrategy createParrotStrategy(ParrotTypeEnum parrotType) {
        return switch (parrotType) {
            case ParrotTypeEnum.EUROPEAN -> new EuropeanParrotStrategy();
            case ParrotTypeEnum.AFRICAN -> new AfricanParrotStrategy();
            case ParrotTypeEnum.NORWEGIAN_BLUE -> new NorwegianBlueParrotStrategy();
        };
    }
}
