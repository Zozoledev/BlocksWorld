package planning;

import java.util.*;
import modelling.Variable;

public class DijkstraPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal but;

    private boolean countingActive = true;
    private int nodeCount = 0;


    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal but) {
        this.initialState = initialState;
        this.actions = actions;
        this.but = but;
    }

    public void activateNodeCount(boolean activate) {
        this.countingActive = activate;
    }

    public int getNodeCount() {
        return nodeCount;
    }
    @Override
    public Map<Variable, Object> getInitialState(){
        return this.initialState;
    }

    @Override
    public Set<Action> getActions(){
        return this.actions;
    }

    @Override
    public Goal getGoal(){
        return this.but;
    }

    @Override
    public List<Action> plan() {
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        father.put(this.initialState, null);
        distance.put(this.initialState, 0.0);
        Set<Map<Variable, Object>> open = new HashSet<>();
        open.add(this.initialState);
        while (!open.isEmpty()) {
            Map<Variable, Object> instantiation = argmin(open, distance);
            if (countingActive) {
                System.out.println("taille node = " + nodeCount++);
            }
            open.remove(instantiation);
            if (but.isSatisfiedBy(instantiation)) {
                return getDijkstraPlan(father, plan, instantiation);
            }
            for (Action action : this.actions) {
                if (action.isApplicable(instantiation)) {
                    Map<Variable, Object> next = action.successor(instantiation);
                    if (!distance.containsKey(next)) {
                        distance.put(next, Double.POSITIVE_INFINITY);
                    }
                    double candidate = distance.get(instantiation) + action.getCost();
                    if (distance.get(next) > candidate) {
                        distance.put(next, candidate);
                        father.put(next, instantiation);
                        plan.put(next, action);
                        open.add(next);
                    }
                }
            }
        }
        return null;
    }

    private Map<Variable, Object> argmin(Set<Map<Variable, Object>> open, Map<Map<Variable, Object>, Double> distance) {
        Map<Variable, Object> best = null;
        double bestDistance = Double.POSITIVE_INFINITY;
        for (Map<Variable, Object> state : open) {
            double d = distance.get(state);
            if (d < bestDistance) {
                bestDistance = d;
                best = state;
            }
        }
        return best;
    }

    private List<Action> getDijkstraPlan(
            Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> plan,
            Map<Variable, Object> goal) {

        Queue<Action> dijPlan = new LinkedList<>();

        while (father.get(goal) != null) {
            dijPlan.add(plan.get(goal));
            goal = father.get(goal);
        }

        List<Action> result = new ArrayList<>(dijPlan);
        Collections.reverse(result);
        return result;
    }
}

