package planning;

import java.util.*;
import modelling.Variable;
import modelling.BooleanVariable;

public class CompareSondes {

    public static void main(String[] args) {

        Variable a = new BooleanVariable("a");
        Variable b = new BooleanVariable("b");
        Variable c = new BooleanVariable("c");

        Map<Variable, Object> initialState = new HashMap<>();
        initialState.put(a, false);
        initialState.put(b, false);
        initialState.put(c, false);

        Map<Variable, Object> pre1 = new HashMap<>();
        pre1.put(a, false);
        Map<Variable, Object> eff1 = new HashMap<>();
        eff1.put(a, true);
        Action action1 = new BasicAction(pre1, eff1, 1);

        Map<Variable, Object> pre2 = new HashMap<>();
        pre2.put(a, true);
        Map<Variable, Object> eff2 = new HashMap<>();
        eff2.put(b, true);
        Action action2 = new BasicAction(pre2, eff2, 1);

        Map<Variable, Object> pre3 = new HashMap<>();
        pre3.put(b, true);
        Map<Variable, Object> eff3 = new HashMap<>();
        eff3.put(c, true);
        Action action3 = new BasicAction(pre3, eff3, 1);

        Set<Action> actions = new HashSet<>();
        actions.add(action1);
        actions.add(action2);
        actions.add(action3);

        Map<Variable, Object> goalInst = new HashMap<>();
        goalInst.put(c, true);
        Goal goal = new BasicGoal(goalInst);

        DFSPlanner dfs = new DFSPlanner(initialState, actions, goal);
        BFSPlanner bfs = new BFSPlanner(initialState, actions, goal);
        DijkstraPlanner dijkstra = new DijkstraPlanner(initialState, actions, goal);
        Heuristic h0 = state -> 0f;
        AStarPlanner astar = new AStarPlanner(initialState, actions, goal, h0);

        dfs.activateNodeCount(true);
        bfs.activateNodeCount(true);
        dijkstra.activateNodeCount(true);
        astar.activateNodeCount(true);

        List<Action> planDfs = dfs.plan();
        List<Action> planBfs = bfs.plan();
        List<Action> planDijkstra = dijkstra.plan();
        List<Action> planAstar = astar.plan();

        System.out.println("DFS      : " + dfs.getNodeCount() + " noeuds explorés, plan de taille " + (planDfs == null ? "aucun plan" : planDfs.size()));
        System.out.println("BFS      : " + bfs.getNodeCount() + " noeuds explorés, plan de taille " + (planBfs == null ? "aucun plan" : planBfs.size()));
        System.out.println("Dijkstra : " + dijkstra.getNodeCount() + " noeuds explorés, plan de taille " + (planDijkstra == null ? "aucun plan" : planDijkstra.size()));
        System.out.println("A*       : " + astar.getNodeCount() + " noeuds explorés, plan de taille " + (planAstar == null ? "aucun plan" : planAstar.size()));
    }
}