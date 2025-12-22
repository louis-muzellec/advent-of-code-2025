package dev.lmuzellec.adventofcode.input;

import java.util.List;
import java.util.stream.Stream;

public class ListInputRetriever implements InputRetriever {

    private final List<String> input;

    public ListInputRetriever(String... input) {
        this.input = List.of(input);
    }

    @Override
    public Stream<String> retrieveInput() {
        return input.stream();
    }
}
