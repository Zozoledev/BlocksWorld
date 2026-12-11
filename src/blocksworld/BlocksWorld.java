package blocksworld;

import java.util.*;
import modelling.*;

public class BlocksWorld {

    private int nBlocks;
    private int mPiles;
    private BlocksWorldVariables variables;

    public BlocksWorld(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
        this.variables = new BlocksWorldVariables(nBlocks, mPiles);
    }

    public int getnBlocks() {
        return nBlocks;
    }

    public int getmPiles() {
        return mPiles;
    }

    public BlocksWorldVariables getVariables() {
        return variables;
    }

    public Set<Constraint> getConstraints() {
        Set<Constraint> constraints = new HashSet<>();
        for (int b = 0; b < nBlocks; b++) {
            for (int bPrime = b + 1; bPrime < nBlocks; bPrime++) {
                constraints.add(new DifferenceConstraint(variables.getOnB(b), variables.getOnB(bPrime)));
            }
        }
        for (int b = 0; b < nBlocks; b++) {
            for (int bPrime = 0; bPrime < nBlocks; bPrime++) {
                if (b != bPrime) {
                    Set<Object> s1 = new HashSet<>();
                    s1.add(bPrime);
                    Set<Object> s2 = new HashSet<>();
                    s2.add(true);
                    constraints.add(new Implication(variables.getOnB(b), s1, variables.getFixedB(bPrime), s2));
                }
            }
        }
        for (int b = 0; b < nBlocks; b++) {
            for (int p = 0; p < mPiles; p++) {
                Set<Object> s1 = new HashSet<>();
                s1.add(-(p + 1));
                Set<Object> s2 = new HashSet<>();
                s2.add(false);
                constraints.add(new Implication(variables.getOnB(b), s1, variables.getFreeB(p), s2));
            }
        }
        return constraints;
    }

    public Map<Variable, Object> getInstantiation(List<List<Integer>> stacks) {
        Map<Variable, Object> inst = new HashMap<>();
        for (int p = 0; p < mPiles; p++) {
            boolean empty = p >= stacks.size() || stacks.get(p).isEmpty();
            inst.put(variables.getFreeB(p), empty);
            if (!empty) {
                List<Integer> stack = stacks.get(p);
                for (int i = 0; i < stack.size(); i++) {
                    int b = stack.get(i);
                    inst.put(variables.getOnB(b), i == 0 ? -(p + 1) : stack.get(i - 1));
                    inst.put(variables.getFixedB(b), i < stack.size() - 1);
                }
            }
        }
        return inst;
    }
}