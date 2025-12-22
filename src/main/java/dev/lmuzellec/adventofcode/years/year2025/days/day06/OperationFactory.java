package dev.lmuzellec.adventofcode.years.year2025.days.day06;

public class OperationFactory {
    public static Operation create(String operation) {
        return switch (operation) {
            case "+" -> new Sum();
            case "*" -> new Mult();
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };
    }
}
