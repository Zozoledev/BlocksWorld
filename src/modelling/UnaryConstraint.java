package modelling;

import java.util.*;

public class UnaryConstraint implements Constraint{

    private Variable v;
    private Set<Object> s;

    public UnaryConstraint(Variable v, Set<Object> s){
        this.v = v;
        this.s = s;
    }

    @Override
    public Set<Variable> getScope(){
        Set<Variable> scope = new HashSet<Variable>(Arrays.asList(v));
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instantiation){
        if(!instantiation.containsKey(v)){
            throw new IllegalArgumentException("Variable " + v.getName() + "n'est pas instancié");
        }
        return s.contains(instantiation.get(v));
    }


}