package planning;
import java.util.*;
import modelling.Variable;

public interface Goal{

    public boolean isSatisfiedBy(Map<Variable,Object> state);

}