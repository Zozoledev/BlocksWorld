package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public class MACSolver extends AbstractSolver{

    private ArcConsistency ac;

    public MACSolver(Set<Variable> variables, Set<Constraint> constraints){
        super(variables,constraints);
        this.ac = new ArcConsistency(constraints);
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Set<Object>> eDomains = new HashMap<>();
        for (Variable v : this.variables) {
            eDomains.put(v, new HashSet<>(v.getDomain()));
        }
        LinkedList<Variable> varNInst = new LinkedList<>(variables);
        return mac(new HashMap<>(), varNInst, eDomains);
    }

    private Map<Variable, Object> mac(Map<Variable, Object> inst, LinkedList<Variable> varNInst, Map<Variable, Set<Object>> eDomains){
        if(varNInst.isEmpty()){
            return inst;
        }
        if(!ac.ac1(eDomains)){
            return null;
        }
        Variable xi = varNInst.removeFirst();
        for(Object vi : new ArrayList<>(eDomains.get(xi))){
            Map<Variable, Object> newInst = new HashMap<>(inst);
            newInst.put(xi,vi);
            if (isConsistent(newInst)) {
                Map<Variable, Set<Object>> newDomains = copy(eDomains);
                Set<Object> single = new HashSet<>();
                single.add(vi);
                newDomains.put(xi, single);
                Map<Variable, Object> res = mac(newInst, varNInst, newDomains);
                if (res != null) {
                    return res;
                }
            }
        }
        varNInst.addFirst(xi);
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