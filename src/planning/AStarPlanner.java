package planning;

import java.util.*;
import modelling.Variable;

public class AStarPlanner implements Planner{

    private Map<Variable, Object> initalState;
    private Set<Action> actions;
    private Goal goal;
    private Heuristic heuristic;

    private boolean countingActive = true;
    private int nodeCount = 0;

    public AStarPlanner(Map<Variable, Object> initalState, Set<Action> actions, Goal goal, Heuristic heuristic) {
        this.initalState = initalState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
    }

    public void activateNodeCount(boolean activate) {
        this.countingActive = activate;
    }

    public List<Action> plan(){
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Double> value = new HashMap<>();
        Set<Map<Variable, Object>> open = new HashSet<>();
        father.put(this.initalState, null);
        distance.put(this.initalState, 0.0);
        value.put(this.initalState, 0.0 + this.heuristic.estimate(this.initalState));
        open.add(this.initalState);
        while (!open.isEmpty()) {
            Map<Variable, Object> instantiation = argmin(open,value);
            if (countingActive) {
                System.out.println("taille node = " + nodeCount++);
            }
            if (this.goal.isSatisfiedBy(instantiation)) {
                return getBfsPlan(father, plan, instantiation);
            }
            open.remove(instantiation);
            for (Action action : this.actions) {
                if(action.isApplicable(instantiation)) {
                    Map<Variable, Object> next = action.successor(instantiation);
                    if (!distance.containsKey(next)) {
                        distance.put(next, Double.POSITIVE_INFINITY);
                    }
                    double candidate = distance.get(instantiation) + action.getCost();
                    if (distance.get(next) > candidate) {
                        distance.put(next, candidate);
                        value.put(next, candidate + heuristic.estimate(next));
                        father.put(next, instantiation);
                        plan.put(next, action);
                        open.add(next);
                    }
                }

            }
        }
        return null;
    }

    private Map<Variable, Object> argmin(Set<Map<Variable, Object>> open, Map<Map<Variable, Object>, Double> value) {
        Map<Variable, Object> best = null;
        double bestValue = Double.POSITIVE_INFINITY;
        for (Map<Variable, Object> state : open){
            double v = value.get(state);
            if (v < bestValue) {
                bestValue = v;
                best = state;
            }
        }
        return best;
    }

    public Map<Variable, Object> getInitialState(){
        return this.initalState;
    }

    public Set<Action> getActions(){
        return this.actions;
    }

    public Goal getGoal(){
        return this.goal;
    }

    public int getNodeCount(){
        return nodeCount;
    }

    private List<Action> getBfsPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father, Map<Map<Variable, Object>, Action> plan, Map<Variable, Object> goal) {
        Queue<Action> bfsPlan = new LinkedList<>();
        while (father.get(goal) != null) {
            bfsPlan.add(plan.get(goal));
            goal = father.get(goal);
        }
        List<Action> result = new ArrayList<>(bfsPlan);
        System.out.println("Calcul terminé reverse en cours");
        Collections.reverse(result);

        return result;
    }

}