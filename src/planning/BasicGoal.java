package planning;

import java.util.*;
import modelling.Variable;

public class BasicGoal implements Goal{

    private Map<Variable, Object> instPartielle;

    public BasicGoal(Map<Variable, Object> instPartielle){
        this.instPartielle = instPartielle;
    }

    public boolean isSatisfiedBy(Map<Variable,Object> state){
        for (Variable v : this.instPartielle.keySet()) {
            Object vAttendu = this.instPartielle.get(v);
            Object value = state.get(v);
            if (!Objects.equals(value, vAttendu)) {
                return false;
            }
        }
        return true;
    }
}