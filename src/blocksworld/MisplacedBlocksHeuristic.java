package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

public class MisplacedBlocksHeuristic implements Heuristic{

    private BlocksWorldVariables vars;
    private Map<Variable, Object> goal;
    private int nBlocks;

    public MisplacedBlocksHeuristic(BlocksWorld world, Map<Variable, Object> goal){
        this.vars = world.getVariables();
        this.nBlocks = world.getnBlocks();
        this.goal = goal;
    }

    @Override
    public float estimate(Map<Variable, Object> state){
        int cp = 0;
        for(int b = 0; b < nBlocks; b++){
            Variable on = vars.getOnB(b);
            if(goal.containsKey(on) && !goal.get(on).equals(state.get(on))){
                cp++;
            }
        }
        return cp;
    }
}
