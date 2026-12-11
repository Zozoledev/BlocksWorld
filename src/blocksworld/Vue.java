package blocksworld;

import bwgenerator.BWGenerator;
import bwgeneratordemo.Demo;
import bwmodel.BWState;
import bwmodel.BWStateBuilder;
import bwui.BWComponent;
import bwui.BWIntegerGUI;
import modelling.Variable;
import planning.*;
import planning.Action;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;


public class Vue {

    private static Map<Variable, Object> goalFromStacks(BlocksWorld world, List<List<Integer>> stacks){
        Map<Variable, Object> full = world.getInstantiation(stacks);
        Map<Variable, Object> goal = new HashMap<>();
        for (int b = 0; b < world.getnBlocks(); b++){
            Variable on = world.getVariables().getOnB(b);
            goal.put(on, full.get(on));
        }
        return goal;
    }


    private static BWState<Integer> makeBWState(BlocksWorld world, Map<Variable, Object> inst) {
        int n = world.getnBlocks();
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n);
        for (int b = 0; b < n; b++) {
            Variable onB = world.getVariables().getOnB(b);
            int under = (int) inst.get(onB);
            if (under >= 0) {
                builder.setOn(b, under);
            }
        }
        return builder.getState();
    }

    public static void main(String[] args) {
        int nblock = 8;
        int mPiles = 5;
        boolean doRandom = true;


        BlocksWorld world = new BlocksWorld(nblock, mPiles);
        int n = world.getnBlocks();

        List<List<Integer>> stacks = new ArrayList<>();
        BWGenerator bwGenerator = new BWGenerator(nblock, mPiles);
        Random random = new Random();
        if(!doRandom){
            stacks = List.of(List.of(), List.of(), List.of(), List.of(), List.of(0,1,2,3,4));
        }else{
            stacks =  bwGenerator.generate(random);

        }

        System.out.println("Point de départ : " + stacks);


        Map<Variable, Object> init = world.getInstantiation(stacks);
        Set<Action> actions = new BlocksWorldActions(world).getActions();

        List<List<Integer>> goalStacks = new ArrayList<>();
        if(!doRandom){
            goalStacks = List.of(List.of(0), List.of(1), List.of(2), List.of(3), List.of(4));

        }else{
            goalStacks = bwGenerator.generate(random);
        }

        System.out.println("Point de d'arrivé : " + goalStacks);
        Map<Variable, Object> goalMap = goalFromStacks(world, goalStacks);
        Goal goal = new BasicGoal(goalMap);
        System.out.println("Résolution encours");
        List<Action> plan = new AStarPlanner(init, actions, goal, new SupportedBlocksHeuristic(world, goalMap)).plan();
        if(plan != null){
            System.out.println("Résolution terminée");
        }

        BWIntegerGUI gui = new BWIntegerGUI(n);
        JFrame frame = new JFrame("BlocksWorld");
        BWComponent<Integer> component = gui.getComponent(makeBWState(world, init));
        component.setPreferredSize(new Dimension(800, 600));
        frame.add(component);
        frame.pack();
        frame.setVisible(true);

        if (plan != null) {
            final Map<Variable, Object> start = init;
            final boolean[] running = {false}; // évite de lancer deux animations en même temps

            component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke("ENTER"), "playPlan");

            component.getActionMap().put("playPlan", new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    if (running[0]) return;
                    running[0] = true;

                    new Thread(() -> {
                        Map<Variable, Object> state = start;
                        SwingUtilities.invokeLater(() ->
                                component.setState(makeBWState(world, start)));

                        for (Action a : plan) {
                            try { Thread.sleep(500); }
                            catch (InterruptedException ex) { ex.printStackTrace(); }
                            state = a.successor(state);
                            final Map<Variable, Object> s = state;
                            SwingUtilities.invokeLater(() ->
                                    component.setState(makeBWState(world, s)));
                        }
                        running[0] = false;
                    }).start();
                }
            });
        }
    }

}
