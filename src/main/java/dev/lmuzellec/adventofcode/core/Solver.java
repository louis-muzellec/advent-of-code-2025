package dev.lmuzellec.adventofcode.core;

public interface Solver<T, R> {
    R solve(T input);
}
