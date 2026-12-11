package cp;

import java.util.*;
import modelling.Constraint;
import modelling.Variable;

public class RandomValueHeuristic implements ValueHeuristic{
    private Random rand;

    public RandomValueHeuristic(Random rand) {
        this.rand = rand;
    }

    @Override
    public List<Object> ordering(Variable variable, Set<Object> domain){
        List<Object> res = new ArrayList<>(domain);
        Collections.shuffle(res, rand);
        return res;
    }
}