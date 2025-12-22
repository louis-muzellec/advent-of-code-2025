package dev.lmuzellec.adventofcode;

import dev.lmuzellec.adventofcode.core.Solver;

import java.util.stream.Stream;

public abstract class SolverMain<T, R> implements Solver<T, R> {

    static void main() {

    }

    abstract T buildInput(Stream<String> input);
}
