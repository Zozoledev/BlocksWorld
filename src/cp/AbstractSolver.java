package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public abstract class AbstractSolver implements Solver{

    protected Set<Variable> variables;
    protected Set<Constraint> constraint;

    public AbstractSolver(Set<Variable> variables, Set<Constraint> constraint) {
        this.variables = variables;
        this.constraint = constraint;
    }

    public boolean isConsistent(Map<Variable,Object> partielAff){
        for(Constraint c : constraint){
            Set<Variable> scope = c.getScope();
            if ( partielAff.keySet().containsAll(scope)){
                if(!c.isSatisfiedBy(partielAff)){
                    return false;
                }
            }
        }
        return true;
    }

}