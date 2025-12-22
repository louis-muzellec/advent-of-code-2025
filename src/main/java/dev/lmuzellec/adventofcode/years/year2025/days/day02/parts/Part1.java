package dev.lmuzellec.adventofcode.years.year2025.days.day02.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day02.Day02;
import dev.lmuzellec.adventofcode.years.year2025.days.day02.ProductIdRange;

import java.util.List;

@Part(1)
public class Part1 implements Day02<Long> {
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

        for (int size = productIdRange.firstId().length(); size <= productIdRange.lastId().length(); size++) {
            if (size % 2 != 0) {
                continue;
            }

            String firstHalfId = productIdRange.firstId().length() == size ?
                    productIdRange.firstId().substring(0, size / 2) :
                    powerOfTen((size / 2) - 1) + "";

            for (Long idHalf = Long.parseLong(firstHalfId); Long.parseLong("" + idHalf + idHalf) <= productIdRange.last(); idHalf++) {
                if (Long.parseLong("" + idHalf + idHalf) >= productIdRange.first()) {
                    invalidIdsSum += Long.parseLong("" + idHalf + idHalf);
                }
            }
        }

        return invalidIdsSum;
    }

    static final int[] POWERS_OF_10 = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    static int powerOfTen(int pow) {
        return POWERS_OF_10[pow];
    }
}
