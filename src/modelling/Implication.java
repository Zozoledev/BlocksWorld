package modelling;

import java.util.*;

public class Implication implements Constraint {

    private Variable v1;
    private Set<Object> s1;
    private Variable v2;
    private Set<Object> s2;

    public Implication(Variable v1, Set<Object> s1, Variable v2, Set<Object> s2){
        this.v1 = v1;
        this.s1 = s1;
        this.v2 = v2;
        this.s2 = s2;
    }

    @Override
    public Set<Variable> getScope(){
        Set<Variable> scope = new HashSet<Variable>(Arrays.asList(v1,v2));
        return scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> instantiation){
        if(!instantiation.containsKey(v1) || !instantiation.containsKey(v2)){
            throw new  IllegalArgumentException("Il manque des variables");
        }
        Object o1 = instantiation.get(v1);
        if(!s1.contains(o1)){
            return true;
        }
        Object o2 = instantiation.get(v2);
        return s2.contains(o2);
    }

}