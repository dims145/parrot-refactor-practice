package parrot.contract;

public interface ParrotStrategy {
    double getSpeed(double voltage, int numberOfCoconuts);

    String getCry();
}
