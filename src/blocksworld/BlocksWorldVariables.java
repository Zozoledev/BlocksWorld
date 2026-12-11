package blocksworld;

import java.util.*;
import modelling.*;

public class BlocksWorldVariables {

    private int nBlocks;
    private int mPiles;

    private Map<Integer, Variable> onB = new HashMap<>();
    private Map<Integer, BooleanVariable> fixedB = new HashMap<>();
    private Map<Integer, BooleanVariable> freeB = new HashMap<>();

    public BlocksWorldVariables(int nBlocks, int mPiles) {
        this.nBlocks = nBlocks;
        this.mPiles = mPiles;
        for(int block = 0; block < nBlocks; block++){
            Set<Object> domain = new HashSet<>();
            for(int pile = 0; pile < mPiles; pile++){
                domain.add(-(pile+1));
            }
            for(int bPrime = 0; bPrime < nBlocks; bPrime++){
                if(bPrime != block){
                    domain.add(bPrime);
                }
            }
            onB.put(block, new Variable("on_" + block, domain));
            fixedB.put(block, new BooleanVariable("fixed_" + block));
        }
        // Variable free_block pour chaque pile
        for(int pile = 0; pile < mPiles; pile++){
            freeB.put(pile, new BooleanVariable("free_" + pile));
        }
    }

    public Variable getOnB(int block) {
        return onB.get(block);
    }

    public BooleanVariable getFixedB(int block) {
        return fixedB.get(block);
    }

    public BooleanVariable getFreeB(int block) {
        return freeB.get(block);
    }

    public int getnBlocks() {
        return this.nBlocks;
    }

    public int getmPiles() {
        return this.mPiles;
    }

    public Set<Variable> getBlocks(){
        Set<Variable> blocks = new HashSet<>();
        blocks.addAll(onB.values());
        blocks.addAll(fixedB.values());
        blocks.addAll(freeB.values());
        return blocks;
    }
}