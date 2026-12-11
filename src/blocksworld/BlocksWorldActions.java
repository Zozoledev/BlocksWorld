package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

public class BlocksWorldActions{

    private int nBlocks;
    private int mPiles;
    private BlocksWorldVariables vars;

    public BlocksWorldActions(BlocksWorld world){
        this.nBlocks = world.getnBlocks();
        this.mPiles = world.getmPiles();
        this.vars = world.getVariables();
    }

    public Set<Action> getActions(){
        Set<Action> actions = new HashSet<>();
        for(int b = 0; b < nBlocks; b++){
            for(int b1 = 0; b1 < nBlocks; b1++){
                for(int b2 = 0; b2 < nBlocks; b2++){
                    if(b != b1 && b != b2 && b1 != b2){
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(vars.getOnB(b), b1);
                        pre.put(vars.getFixedB(b), false);
                        pre.put(vars.getFixedB(b2), false);
                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(vars.getOnB(b), b2);
                        eff.put(vars.getFixedB(b1), false);
                        eff.put(vars.getFixedB(b2), true);
                        actions.add(new BlocksWorldAction(pre, eff, 1, "bloc " + b + " : du bloc " + b1 + " vers le bloc " + b2));
                    }
                }
            }
            for(int b1 = 0; b1 < nBlocks; b1++){
                for(int p = 0; p < mPiles; p++){
                    if(b != b1){
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(vars.getOnB(b), b1);
                        pre.put(vars.getFixedB(b), false);
                        pre.put(vars.getFreeB(p), true);
                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(vars.getOnB(b), -(p + 1));
                        eff.put(vars.getFixedB(b1), false);
                        eff.put(vars.getFreeB(p), false);
                        actions.add(new BlocksWorldAction(pre, eff, 1, "bloc " + b + " : du bloc " + b1 + " vers la pile " + p));
                    }
                }
            }
            for(int p = 0; p < mPiles; p++){
                for(int b2 = 0; b2 < nBlocks; b2++){
                    if(b != b2){
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(vars.getOnB(b), -(p + 1));
                        pre.put(vars.getFixedB(b), false);
                        pre.put(vars.getFixedB(b2), false);
                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(vars.getOnB(b), b2);
                        eff.put(vars.getFreeB(p), true);
                        eff.put(vars.getFixedB(b2), true);
                        actions.add(new BlocksWorldAction(pre, eff, 1, "bloc " + b + " : de la pile " + p + " vers le bloc " + b2));
                    }
                }
            }
            for(int p = 0; p < mPiles; p++){
                for(int p2 = 0; p2 < mPiles; p2++){
                    if(p != p2){
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(vars.getOnB(b), -(p + 1));
                        pre.put(vars.getFixedB(b), false);
                        pre.put(vars.getFreeB(p2), true);
                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(vars.getOnB(b), -(p2 + 1));
                        eff.put(vars.getFreeB(p), true);
                        eff.put(vars.getFreeB(p2), false);
                        actions.add(new BlocksWorldAction(pre, eff, 1, "bloc " + b + " : de la pile " + p + " vers la pile " + p2));
                    }
                }
            }
        }
        return actions;
    }
}
