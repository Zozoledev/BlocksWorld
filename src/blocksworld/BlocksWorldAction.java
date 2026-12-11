package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

public class BlocksWorldAction extends BasicAction{

    private String description;

    public BlocksWorldAction(Map<Variable, Object> precondition, Map<Variable, Object> effet, int cout, String description){
        super(precondition, effet, cout);
        this.description = description;
    }

    @Override
    public String toString(){
        return description;
    }
}
