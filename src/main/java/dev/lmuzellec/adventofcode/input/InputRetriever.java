package dev.lmuzellec.adventofcode.input;

import java.util.stream.Stream;

public interface InputRetriever {
    Stream<String> retrieveInput();
}
