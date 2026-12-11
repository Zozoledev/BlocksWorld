package cp;

import java.util.*;
import modelling.Constraint;
import modelling.Variable;

public class DomainSizeVariableHeuristic implements VariableHeuristic{

    private boolean greatest;

    public DomainSizeVariableHeuristic(boolean greatest){
        this.greatest = greatest;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains){
        Variable best = null;
        int max = 0;
        for(Variable v : variables){
            int size = domains.get(v).size();
            if(best == null || (this.greatest ? size > max : size < max)) {
                best = v;
                max = size;
            }
        }
        return best;
    }
}