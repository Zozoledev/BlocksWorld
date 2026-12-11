package blocksworld;

import java.util.*;
import modelling.Variable;
import planning.*;

public class DemoPlanning{

    private static Map<Variable, Object> goalFromStacks(BlocksWorld world, List<List<Integer>> stacks){
        Map<Variable, Object> full = world.getInstantiation(stacks);
        Map<Variable, Object> goal = new HashMap<>();
        for (int b = 0; b < world.getnBlocks(); b++){
            Variable on = world.getVariables().getOnB(b);
            goal.put(on, full.get(on));
        }
        return goal;
    }

    private static void report(String name, Planner planner, int nodeCount, long start, long end, List<Action> plan){
        double ms = (end - start) / 1_000_000.0;
        System.out.println(name + " : " + ms + " ms, " + nodeCount + " noeuds");
        if(plan == null){
            System.out.println("aucun plan");
        }
        else{
            System.out.println("plan de " + plan.size() + " actions :");
            if(plan.size() <= 12){
                for(Action a : plan){
                    System.out.println(" - " + a);
                }
            }
        }
    }

    public static void main(String[] args){
        int n = 5, m = 3;
        BlocksWorld world = new BlocksWorld(n, m);

        List<List<Integer>> initStacks = List.of(List.of(0, 1, 2), List.of(3, 4), List.of());
        Map<Variable, Object> init = world.getInstantiation(initStacks);

        List<List<Integer>> goalStacks = List.of(List.of(4, 3, 2), List.of(1, 0), List.of());
        Map<Variable, Object> goalMap = goalFromStacks(world, goalStacks);
        Goal goal = new BasicGoal(goalMap);

        Set<Action> actions = new BlocksWorldActions(world).getActions();
        System.out.println("Initial : " + initStacks + "\nBut : " + goalStacks + "  (" + actions.size() + " actions)");

        DFSPlanner dfs = new DFSPlanner(init, actions, goal);
        BFSPlanner bfs = new BFSPlanner(init, actions, goal);
        DijkstraPlanner dij = new DijkstraPlanner(init, actions, goal);
        AStarPlanner astar1 = new AStarPlanner(init, actions, goal, new MisplacedBlocksHeuristic(world, goalMap));
        AStarPlanner astar2 = new AStarPlanner(init, actions, goal, new SupportedBlocksHeuristic(world, goalMap));

        dfs.activateNodeCount(true);
        bfs.activateNodeCount(true);
        dij.activateNodeCount(true);
        astar1.activateNodeCount(true);
        astar2.activateNodeCount(true);

        long t = System.nanoTime();
        List<Action> p = dfs.plan();
        report("DFS", dfs, dfs.getNodeCount(), t, System.nanoTime(), p);

        t = System.nanoTime();
        p = bfs.plan();
        report("BFS", bfs, bfs.getNodeCount(), t, System.nanoTime(), p);

        t = System.nanoTime();
        p = dij.plan();
        report("Dijkstra", dij, dij.getNodeCount(), t, System.nanoTime(), p);

        t = System.nanoTime();
        p = astar1.plan();
        report("A* (blocs mal places)", astar1, astar1.getNodeCount(), t, System.nanoTime(), p);

        t = System.nanoTime();
        p = astar2.plan();
        report("A* (blocs bien supportes)", astar2, astar2.getNodeCount(), t, System.nanoTime(), p);
    }
}
/**
 * compilation : javac -cp tests.jar -d bin src/modelling/*.java src/planning/*.java src/cp/*.java src/blocksworld/*.java
 * execution : java -cp "bin:tests.jar" blocksworld.DemoPlanning
 */