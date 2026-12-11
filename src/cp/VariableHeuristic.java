package cp;

import java.util.*;
import modelling.Variable;

public interface VariableHeuristic {
    Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains);
}