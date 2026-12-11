package cp;

import java.util.*;
import modelling.Constraint;
import modelling.Variable;

public class HeuristicMACSolver extends AbstractSolver{

    private ArcConsistency ac;
    private VariableHeuristic varHeuristic;
    private ValueHeuristic valHeuristic;

    public HeuristicMACSolver(Set<Variable> variables, Set<Constraint> constraints, VariableHeuristic varHeuristic, ValueHeuristic valHeuristic){
        super(variables,constraints);
        this.ac = new ArcConsistency(constraints);
        this.varHeuristic = varHeuristic;
        this.valHeuristic = valHeuristic;
    }

    @Override
    public Map<Variable, Object> solve(){
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }
        return mac(new HashMap<>(), new HashSet<>(variables), domains);
    }

    private Map<Variable, Object> mac(Map<Variable, Object> inst, Set<Variable> varNInst, Map<Variable, Set<Object>> eDomains){
        if(varNInst.isEmpty()){
            return inst;
        }
        if(!ac.ac1(eDomains)){
            return null;
        }
        Variable xi = varHeuristic.best(varNInst,eDomains);
        Set<Variable> newVarNInst = new HashSet<>(varNInst);
        newVarNInst.remove(xi);
        for(Object vi : new ArrayList<>(eDomains.get(xi))){
            Map<Variable, Object> newInst = new HashMap<>(inst);
            newInst.put(xi,vi);
            if (isConsistent(newInst)) {
                Map<Variable, Set<Object>> newDomains = copy(eDomains);
                Set<Object> single = new HashSet<>();
                single.add(vi);
                newDomains.put(xi, single);
                Map<Variable, Object> res = mac(newInst, newVarNInst, newDomains);
                if (res != null) {
                    return res;
                }
            }
        }
        return null;
    }

    private Map<Variable, Set<Object>> copy(Map<Variable, Set<Object>> domains) {
        Map<Variable, Set<Object>> c = new HashMap<>();
        for (Map.Entry<Variable, Set<Object>> e : domains.entrySet()) {
            c.put(e.getKey(), new HashSet<>(e.getValue()));
        }
        return c;
    }

}