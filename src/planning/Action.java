package planning;

import java.util.*;
import modelling.Variable;

public interface Action {

    public boolean isApplicable(Map<Variable, Object> instantiation);

    public Map<Variable, Object> successor(Map<Variable, Object> instantiation);

    public int getCost();

}