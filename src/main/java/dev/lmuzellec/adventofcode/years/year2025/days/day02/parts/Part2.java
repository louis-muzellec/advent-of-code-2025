package dev.lmuzellec.adventofcode.years.year2025.days.day02.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day02.Day02;
import dev.lmuzellec.adventofcode.years.year2025.days.day02.ProductIdRange;

import java.util.HashSet;
import java.util.List;

@Part(2)
public class Part2 implements Day02<Long> {
    @Override
    public Long solve(List<ProductIdRange> input) {
        var invalidIdsSum = 0L;

        for (var productIdRange : input) {
            invalidIdsSum += getInvalidIdsSum(productIdRange);
        }

        return invalidIdsSum;
    }

    private Long getInvalidIdsSum(ProductIdRange productIdRange) {
        var invalidIdsSum = 0L;
        var knownInvalidIds = new HashSet<Long>();

        for (int sequenceRepetition = productIdRange.lastId().length(); sequenceRepetition > 1; sequenceRepetition--) {

            long sequence = 1;
            long reconstructedId;
            do {
                reconstructedId = reconstructId(sequence, sequenceRepetition);
                if (reconstructedId >= productIdRange.first() && reconstructedId <= productIdRange.last() && !knownInvalidIds.contains(reconstructedId)) {
                    invalidIdsSum += reconstructedId;
                    knownInvalidIds.add(reconstructedId);
                }
                sequence++;
            } while (reconstructedId <= productIdRange.last());

        }

        return invalidIdsSum;
    }

    private Long reconstructId(Long sequence, int repetition) {
        return Long.parseLong(String.valueOf(sequence).repeat(Math.max(0, repetition)));
    }

    static final int[] POWERS_OF_10 = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    static int powerOfTen(int pow) {
        return POWERS_OF_10[pow];
    }
}
