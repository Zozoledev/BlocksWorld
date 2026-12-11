package blocksworld;

import java.util.*;
import modelling.*;

public class RegularConfiguration {

    private BlocksWorld world;

    public RegularConfiguration(BlocksWorld world){
        this.world = world;
    }

    public Set<Constraint> getConstraints(){
        int nbB= world.getnBlocks();
        int nbP = world.getmPiles();
        BlocksWorldVariables blocks = world.getVariables();
        Set<Constraint> constraints = new HashSet<>();
        for( int b = 0 ; b < nbB; b++){
            for( int bPrime = 0 ; bPrime < nbB ; bPrime++){
                if(b != bPrime){
                    Set<Object> s1 = new HashSet<>();
                    s1.add(bPrime);
                    Set<Object> s2 = new HashSet<>();
                    int nxt = 2*bPrime - b;
                    if(nxt >= 0 && nxt < nbB && nxt != bPrime){
                        s2.add(nxt);
                    }
                    for( int p = 0; p < nbP; p++){
                        s2.add(-(p+1));
                    }
                    constraints.add(new Implication(blocks.getOnB(b), s1, blocks.getOnB(bPrime), s2));
                }
            }
        }
        return constraints;
    }
}