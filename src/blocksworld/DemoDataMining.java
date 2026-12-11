package blocksworld;

import bwgenerator.BWGenerator;
import datamining.*;


import bwgeneratordemo.Demo;
import modelling.BooleanVariable;


import java.util.List;
import java.util.Random;
import java.util.Set;

public class DemoDataMining {
    public static void main(String[] args) {
        BlocksWorldBooleanVariable vars = new BlocksWorldBooleanVariable(5, 5);
        BooleanDatabase db = new BooleanDatabase(vars.getAllBooleanVariables());
        Random random = new Random();

        for(int i = 0; i < 10000; i++){
            List<List<Integer>> state = Demo.getState(random);
            Set<BooleanVariable> instance = vars.getInstance(state);
            db.add(instance);
        }


        Apriori apriori = new Apriori(db);
        Set<Itemset> motifs = apriori.extract(2/3f);
        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);

        Set<AssociationRule> regles = miner.extract(2/3f, 0.95f);

        System.out.println("Motif fréquent :" + motifs.size());
        for(Itemset item : motifs){
            System.out.println(item.getItems() + " (fréquence = " + item.getFrequency() + ")");
        }

        System.out.println("Règles :  " + regles.size());
        for(AssociationRule ar : regles){
            System.out.println(ar.getPremise() + " -> " + ar.getConclusion() + " | (fréquance : " + ar.getFrequency() + ") | (confiance : " + ar.getConfidence() + ")");
        }




    }
}
