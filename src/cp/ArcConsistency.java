package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public class ArcConsistency {

    private Set<Constraint> constraint;

    public ArcConsistency(Set<Constraint> constraint){
        for(Constraint c : constraint){
            int size = c.getScope().size();
            if(size != 1 && size != 2){
                throw new RuntimeException("Ni unaire ni binaire");
            }
        }
        this.constraint = constraint;
    }

    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domain){
        for(Constraint c : constraint){
            Set<Variable> scope = c.getScope();
            if(scope.size() == 1){
                Variable var = scope.iterator().next();
                Set<Object> values = domain.get(var);
                Set<Object> remove = new HashSet<>();
                for(Object v : values){
                    Map<Variable, Object> instantiation = new HashMap<>();
                    instantiation.put(var,v);
                    if(!c.isSatisfiedBy(instantiation)){
                        remove.add(v);
                    }
                }
                values.removeAll(remove);
            }
        }
        for(Variable v : domain.keySet()){
            if(domain.get(v).isEmpty()){
                return false;
            }
        }
        return true;
    }

    public boolean revise(Variable v1, Set<Object> d1, Variable v2, Set<Object> d2){
        boolean del = false;
        Set<Object> remove = new HashSet<>();
        for(Object val1 : d1){
            boolean viable = false;
            for(Object val2 : d2){
                Map<Variable, Object> instantiation = new HashMap<>();
                instantiation.put(v1,val1);
                instantiation.put(v2,val2);
                boolean satisfied = true;
                for(Constraint c : constraint){
                    Set<Variable> scope = c.getScope();
                    if(scope.size() == 2 && scope.contains(v1) && scope.contains(v2)) {
                        if (!c.isSatisfiedBy(instantiation)) {
                            satisfied = false;
                            break;
                        }
                    }
                }
                if(satisfied){
                    viable = true;
                    break;
                }
            }
            if(!viable){
                remove.add(val1);
            }
        }
        if(!remove.isEmpty()){
            d1.removeAll(remove);
            del = true;
        }
        return del;
    }

    public boolean ac1(Map<Variable, Set<Object>> domain){
        if(!enforceNodeConsistency(domain)){
            return false;
        }
        boolean change = false;
        do{
            change = false;
            for(Variable vi : domain.keySet()){
                for(Variable vj : domain.keySet()){
                    if(!vi.equals(vj)){
                        if(revise(vi,domain.get(vi),vj,domain.get(vj))){
                            change = true;
                        }
                    }
                }
            }
        }while(change);
        for(Variable v : domain.keySet()){
            if(domain.get(v).isEmpty()){
                return false;
            }
        }
        return true;
    }

}