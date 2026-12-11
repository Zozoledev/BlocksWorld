package blocksworld;

import java.util.*;
import modelling.Constraint;
import modelling.Variable;

public class DemoConstraint {

    private static boolean satisfiesAll(Set<Constraint> constraints, Map<Variable, Object> inst) {
        for (Constraint c : constraints) {
            if (!c.isSatisfiedBy(inst)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        BlocksWorld world = new BlocksWorld(5, 3);

        Set<Constraint> base = world.getConstraints();
        Set<Constraint> regular = new HashSet<>(base);
        regular.addAll(new RegularConfiguration(world).getConstraints());
        Set<Constraint> increasing = new HashSet<>(base);
        increasing.addAll(new IncreasingConfiguration(world).getConstraints());

        List<List<List<Integer>>> configs = List.of(
                List.of(List.of(1, 3), List.of(4, 2, 0), List.of()),   // régulière seulement
                List.of(List.of(0, 1, 2, 3, 4), List.of(), List.of()), // régulière et croissante
                List.of(List.of(0, 3), List.of(2, 1, 4), List.of()),   // ni l'une ni l'autre
                List.of(List.of(0, 2, 4), List.of(1, 3), List.of())    // régulière et croissante
        );

        for (List<List<Integer>> config : configs) {
            Map<Variable, Object> inst = world.getInstantiation(config);
            System.out.println("Configuration " + config);
            System.out.println("  régulière : " + satisfiesAll(regular, inst));
            System.out.println("  croissante : " + satisfiesAll(increasing, inst));
        }
    }
}

/**
 * compilation : javac -cp tests.jar -d bin src/modelling/*.java src/planning/*.java src/cp/*.java src/blocksworld/*.java
 * execution : java -cp "bin:tests.jar" blocksworld.DemoConstraint
 */