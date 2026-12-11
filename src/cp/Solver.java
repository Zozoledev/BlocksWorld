package cp;

import java.util.*;
import modelling.Variable;

public interface Solver {
    public Map<Variable, Object> solve();
}