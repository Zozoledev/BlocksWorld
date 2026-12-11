package planning;

import modelling.Variable;
import java.util.*;

public class DFSPlanner implements Planner{

    private Map<Variable, Object> initalState;
    private Set<Action> actions;
    private Goal but;

    private boolean countingActive = false;
    private int nodeCount = 0;

    public DFSPlanner(Map<Variable, Object> initalState, Set<Action> actions, Goal but){
        this.initalState = initalState;
        this.actions = actions;
        this.but = but;
    }

    public void activateNodeCount(boolean activate) {
        this.countingActive = activate;
    }

    public int getNodeCount() {
        return nodeCount;
    }

    public List<Action> plan() {
        Stack<Action> plan = new Stack<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        closed.add(this.initalState);

        boolean found = dfs(this.initalState, plan, closed);
        if (!found) {
            return null;
        }
        return new ArrayList<>(plan);
    }

    public boolean dfs(Map<Variable, Object> instantiation, Stack<Action> plan, Set<Map<Variable, Object>> closed){
        if (countingActive) {
            System.out.println("taille node = " + nodeCount++);
        }
        if (but.isSatisfiedBy(instantiation)){
            return true;
        }
        for (Action action : actions){
            if (action.isApplicable(instantiation)){
                Map<Variable, Object> next = action.successor(instantiation);
                if (!closed.contains(next)){
                    plan.push(action);
                    closed.add(next);
                    boolean success = dfs(next, plan, closed);
                    if (success){
                        return true;
                    }
                    else{
                        plan.pop();
                    }
                }
            }
        }
        return false;
    }

    public Map<Variable, Object> getInitialState(){
        return this.initalState;
    }

    public Set<Action> getActions(){
        return this.actions;
    }

    public Goal getGoal(){
        return this.but;
    }

}