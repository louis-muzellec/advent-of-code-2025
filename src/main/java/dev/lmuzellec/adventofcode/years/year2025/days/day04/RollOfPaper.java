package dev.lmuzellec.adventofcode.years.year2025.days.day04;

import java.util.ArrayList;
import java.util.List;

public class RollOfPaper {
    private final List<RollOfPaper> impactedByRolls = new ArrayList<>();
    private Boolean active = true;

    public Integer size() {
        return impactedByRolls.size();
    }

    public void add(RollOfPaper rollOfPaper) {
        impactedByRolls.add(rollOfPaper);
    }

    public void remove(RollOfPaper rollOfPaper) {
        impactedByRolls.remove(rollOfPaper);
    }

    public Boolean isActive() {
        return active;
    }

    public void delete() {
        active = false;
        for (var rollOfPaper : impactedByRolls) {
            rollOfPaper.remove(this);
        }
    }
}
