package datamining;

import modelling.BooleanVariable;

import java.util.*;


public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner{

    private BooleanDatabase database;

    public AbstractAssociationRuleMiner(BooleanDatabase database){
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }

    public static float confidence(Set<BooleanVariable> premisse, Set<BooleanVariable> conclusion, Set<Itemset> itemsets){
        Set<BooleanVariable> union = new HashSet<>(premisse);
        union.addAll(conclusion);
        return frequency(union, itemsets) / frequency(premisse, itemsets);
    }

    public static float frequency(Set<BooleanVariable> items, Set<Itemset> frequent) {
        for (Itemset itemset : frequent) {
            if (itemset.getItems().equals(items)) {
                return itemset.getFrequency();
            }
        }
        return 0;
    }


}
