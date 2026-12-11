package datamining;

import java.util.*;
import modelling.*;

public class Itemset{

    private Set<BooleanVariable> items;
    private float frequence;

    public Itemset(Set<BooleanVariable> items, float frequence){
        this.items = items;
        this.frequence = frequence;
    }

    public Set<BooleanVariable> getItems(){
        return this.items;
    }

    public float getFrequency(){
        return this.frequence;
    }

    @Override
    public String toString(){
        return items + " (frequénce : " + frequence + ")";
    }
}