package datamining;

import java.util.*;
import modelling.*;

public abstract class AbstractItemsetMiner implements ItemsetMiner{

    protected BooleanDatabase database;
    public static final Comparator<BooleanVariable> COMPARATOR =
            (var1, var2) -> var1.getName().compareTo(var2.getName());

    public AbstractItemsetMiner(BooleanDatabase database){
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase(){
        return this.database;
    }

    public float frequency(Set<BooleanVariable> items){
        int total = database.getTransactions().size();
        if(total==0){
            return 0.0f;
        }
        int cp = 0;
        for(Set<BooleanVariable> transaction : database.getTransactions()){
            if(transaction.containsAll(items)){
                cp++;
            }
        }
        return (float) cp / total;
    }



}