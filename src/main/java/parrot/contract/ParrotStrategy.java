package parrot.contract;

public interface ParrotStrategy {
    double getSpeed(double voltage, int numberOfCoconuts, boolean isNailed);

    String getCry(double voltage);
}
