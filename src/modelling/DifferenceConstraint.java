package modelling;

import java.util.*;

public class DifferenceConstraint implements Constraint{

    private Variable var1;
    private Variable var2;

    public DifferenceConstraint(Variable var1, Variable var2) {
        this.var1 = var1;
        this.var2 = var2;
    }


    @Override
    public Set<Variable> getScope() {
        return new HashSet<Variable>(Arrays.asList(var1,var2));
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instantiation){
        if(!instantiation.containsKey(var1) || !instantiation.containsKey(var2)){
            throw new IllegalArgumentException("Il manque des variables");
        }
        return !Objects.equals(instantiation.get(var1),instantiation.get(var2));
    }
}

