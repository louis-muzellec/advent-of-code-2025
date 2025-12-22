package dev.lmuzellec.adventofcode.input;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Stream;

public class ScannerInputRetriever implements InputRetriever {

    @Override
    public Stream<String> retrieveInput() {
        var input = new ArrayList<String>();
        var scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            input.add(scanner.nextLine());
        }
        scanner.close();
        return input.stream();
    }
}
