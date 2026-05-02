package parrot.contract;

import parrot.Parrot;

public interface ParrotStrategy {
    double getSpeed(Parrot parrot);

    String getCry(Parrot parrot);
}
