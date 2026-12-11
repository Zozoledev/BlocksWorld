package planning;

import modelling.Variable;
import java.util.*;

public class BFSPlanner implements Planner {

    private Map<Variable, Object> initalState;
    private Set<Action> actions;
    private Goal but;

    private boolean countingActive = false;
    private int nodeCount = 0;

    public BFSPlanner(Map<Variable, Object> initalState, Set<Action> actions, Goal but) {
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

    public Map<Variable, Object> getInitialState(){
        return this.initalState;
    }

    public Set<Action> getActions(){
        return this.actions;
    }

    public Goal getGoal(){
        return this.but;
    }

    public List<Action> plan() {
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();

        closed.add(this.initalState);
        Queue<Map<Variable, Object>> open = new LinkedList<>();
        open.add(this.initalState);
        father.put(this.initalState, null);

        if (but.isSatisfiedBy(this.initalState)) {
            return new ArrayList<>();
        }
        while (!open.isEmpty()) {
            Map<Variable, Object> instantiation = open.poll();
            if (countingActive) {
                System.out.println("taille node = " + nodeCount++);
            }
            closed.add(instantiation);

            for (Action action : actions) {
                if (action.isApplicable(instantiation)) {
                    Map<Variable, Object> next = action.successor(instantiation);

                    if (!closed.contains(next) && !open.contains(next)) {
                        father.put(next, instantiation);
                        plan.put(next, action);

                        if (but.isSatisfiedBy(next)) {
                            return getBfsPlan(father, plan, next);
                        } else {
                            open.add(next);
                        }
                    }
                }
            }
        }
        return null;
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