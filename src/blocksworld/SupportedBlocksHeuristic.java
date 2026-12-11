package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;


public class SupportedBlocksHeuristic implements Heuristic{

    private BlocksWorldVariables vars;
    private Map<Variable, Object> goal;
    private int nBlocks;

    public SupportedBlocksHeuristic(BlocksWorld world, Map<Variable, Object> goal){
        this.vars = world.getVariables();
        this.nBlocks = world.getnBlocks();
        this.goal = goal;
    }

    private boolean wellPlaced(int b, Map<Variable, Object> state, int depth){
        if (depth > nBlocks){
            return false;
        }
        Variable on = vars.getOnB(b);
        Object current = state.get(on);
        if (goal.containsKey(on) && !goal.get(on).equals(current)){
            return false;
        }
        int under = (Integer) current;
        if (under < 0){
            return true;
        }
        return wellPlaced(under, state, depth + 1);
    }

    @Override
    public float estimate(Map<Variable, Object> state){
        int cp = 0;
        for(int b = 0; b < nBlocks; b++){
            if(!wellPlaced(b, state, 0)){
                cp++;
            }
        }
        return cp;
    }
}
