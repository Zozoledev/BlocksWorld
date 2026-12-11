package blocksworld;

import java.util.*;
import modelling.*;

public class IncreasingConfiguration {

    private final BlocksWorld world;

    public IncreasingConfiguration(BlocksWorld world){
        this.world = world;
    }

    public Set<Constraint> getConstraints(){
        int n = world.getnBlocks();
        int m = world.getmPiles();
        BlocksWorldVariables blocks = world.getVariables();
        Set<Constraint> constraints = new HashSet<>();

        for(int b = 0; b < n; b++){
            Set<Object> allowed = new HashSet<>();
            for(int p = 0; p < m; p++){
                allowed.add(-(p + 1));
            }
            for(int other = 0; other < b; other++){
                allowed.add(other);
            }
            constraints.add(new UnaryConstraint(blocks.getOnB(b), allowed));
        }
        return constraints;
    }
}