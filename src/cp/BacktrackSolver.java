package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public class BacktrackSolver extends AbstractSolver{

    public BacktrackSolver(Set<Variable> variables, Set<Constraint> constraint) {
        super(variables, constraint);
    }

    @Override
    public Map<Variable, Object> solve() {
        LinkedList<Variable> solver = new LinkedList<Variable>(this.variables);
        return rechercher(new HashMap<>(), solver);
    }

    private Map<Variable, Object> rechercher(Map<Variable, Object> assignment, LinkedList<Variable> solver){
        if(solver.isEmpty()){
            return assignment;
        }
        Variable var = solver.removeFirst();
        for(Object val : var.getDomain()){
            Map<Variable, Object> newAssignement = new HashMap<>(assignment);
            newAssignement.put(var, val);
            if(isConsistent(newAssignement)){
                Map<Variable, Object> res = rechercher(newAssignement, solver);
                if( res != null){
                    return res;
                }
            }
        }
        solver.addFirst(var);
        return null;
    }



}