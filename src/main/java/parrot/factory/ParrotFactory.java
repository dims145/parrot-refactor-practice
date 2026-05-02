package parrot.factory;

import parrot.ParrotTypeEnum;
import parrot.contract.ParrotStrategy;
import parrot.strategy.AfricanParrotStrategy;
import parrot.strategy.EuropeanParrotStrategy;
import parrot.strategy.NorwegianBlueParrotStrategy;

public class ParrotFactory {
    public static ParrotStrategy createParrotStrategy(ParrotTypeEnum parrotType) {
        return switch (parrotType) {
            case EUROPEAN -> new EuropeanParrotStrategy();
            case AFRICAN -> new AfricanParrotStrategy();
            case NORWEGIAN_BLUE -> new NorwegianBlueParrotStrategy();
        };
    }
}
