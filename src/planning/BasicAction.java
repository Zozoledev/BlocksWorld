package planning;

import java.util.*;
import modelling.Variable;

public class BasicAction implements Action {

    private Map<Variable, Object> precondition;
    private Map<Variable, Object> effet;
    private int cout;



    public BasicAction(Map<Variable, Object> precondition, Map<Variable, Object> effet, int cout) {
            this.precondition = precondition;
            this.effet = effet;
            this.cout = cout;
    }

    public boolean isApplicable(Map<Variable, Object> instantiation) {
        for (Variable v : this.precondition.keySet()) {
            Object vAttendu = this.precondition.get(v);
            Object value = instantiation.get(v);
            if (!Objects.equals(value, vAttendu)) {
                return false;
            }
        }
        return true;
    }

    public Map<Variable, Object> successor(Map<Variable, Object> instantiation){
        Map<Variable, Object> nouvelEtat = new HashMap<Variable, Object>(instantiation);
        nouvelEtat.putAll(this.effet);
        return nouvelEtat;

    }

    public int getCost(){
        return this.cout;
    }


}