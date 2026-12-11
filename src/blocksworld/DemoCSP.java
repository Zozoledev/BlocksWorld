package blocksworld;

import java.util.*;
import cp.*;
import modelling.*;

public class DemoCSP {

    private static Set<Constraint> union(Set<Constraint> a, Set<Constraint> b){
        Set<Constraint> union = new HashSet<>(a);
        union.addAll(b);
        return union;
    }

    private static boolean satisfiedAll(Set<Constraint> constraints,Map<Variable,Object> solve){
        for(Constraint c : constraints){
            if(!c.isSatisfiedBy(solve)){
                return false;
            }
        }
        return true;
    }

    private static List<List<Integer>> toStack(BlocksWorld world, Map<Variable,Object> solve){
        int b = world.getnBlocks();
        int p = world.getmPiles();
        BlocksWorldVariables var= world.getVariables();
        int[] on = new int[b];
        int[] above = new int[b];
        Arrays.fill(above, -1);
        int[] bottom = new int[p];
        Arrays.fill(bottom, -1);
        for(int i = 0; i < b; i++){
            on[i] = (int) solve.get(var.getOnB(i));
            if(on[i] >= 0){
                above[on[i]] = i;
            }
            else{
                bottom[-on[i] - 1] = i;
            }
        }
        List<List<Integer>> stack = new ArrayList<>();
        for(int j = 0; j < p; j++){
            List<Integer> newStack = new ArrayList<>();
            int x = bottom[j];
            while(x != -1 && newStack.size() <= b){
                newStack.add(x);
                x = above[x];
            }
            stack.add(newStack);
        }
        return stack;
    }

    private static void run(String name,Solver solver, BlocksWorld world, Set<Constraint> constraints){
        long start = System.nanoTime();
        Map<Variable,Object> solve = solver.solve();
        double ms = (System.nanoTime() - start)/1000000.0;
        System.out.println(name + " time: " + ms + " ms");
        if(solve == null){
            System.out.println("Solving failed");
        }
        else{
            System.out.println(toStack(world, solve) + (satisfiedAll(constraints, solve) ? "" : "(Contraintes non satisfaites §!"));
        }
    }

    private static void solveAll(String title, BlocksWorld world, Set<Constraint> constraints){
        System.out.println(title + " (" + world.getnBlocks() + "blocs, " + world.getmPiles() + "piles, " + constraints.size() + " contraintes)");
        Set<Variable> variables = world.getVariables().getBlocks();
        run("Backtrck", new BacktrackSolver(variables, constraints), world, constraints);
        run("MAC", new MACSolver(variables, constraints), world, constraints);
        run("HeuristicMAC (domaine min, aleatoire)", new HeuristicMACSolver(variables, constraints, new DomainSizeVariableHeuristic(false), new RandomValueHeuristic(new Random())), world, constraints);
        run("HeuristicMAC (+ de contrainte, aleatoire)", new HeuristicMACSolver(variables, constraints, new NbConstraintsVariableHeuristic(constraints, true), new RandomValueHeuristic(new Random())), world, constraints);
        System.out.println();
    }

    public static void main(String[] args) {
        BlocksWorld world = new BlocksWorld(5, 3);
        Set<Constraint> base = world.getConstraints();
        Set<Constraint> regular = new RegularConfiguration(world).getConstraints();
        Set<Constraint> increasing = new IncreasingConfiguration(world).getConstraints();
        solveAll("Configuration régulière", world, union(base, regular));
        solveAll("Configuration croissante", world, union(base, increasing));
        solveAll("Configuration régulière et croissante", world, union(union(base, regular), increasing));
    }


}
