package cp;

import java.util.*;
import modelling.Constraint;
import modelling.Variable;

public class NbConstraintsVariableHeuristic implements VariableHeuristic{

    private Set<Constraint> constraints;
    private boolean majo;

    public NbConstraintsVariableHeuristic(Set<Constraint> constraints, boolean majo){
        this.constraints = constraints;
        this.majo = majo;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains){
        Variable best = null;
        int max = 0;
        for(Variable v : variables){
            int n = 0;
            for (Constraint c : constraints) {
                if (c.getScope().contains(v)) {
                    n++;
                }
            }
            if(best == null || (this.majo ? n > max : n < max)) {
                best = v;
                max = n;
            }
        }
        return best;
    }

}