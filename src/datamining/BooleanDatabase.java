package datamining;

import java.util.*;
import modelling.*;

public class BooleanDatabase{

    private Set<BooleanVariable> items;
    private List<Set<BooleanVariable>> transactions;

    public BooleanDatabase(Set<BooleanVariable> items){
        this.items = items;
        this.transactions = new ArrayList<>();
    }

    public void add(Set<BooleanVariable> transaction){
        transactions.add(transaction);
    }

    public Set<BooleanVariable> getItems(){
        return this.items;
    }

    public List<Set<BooleanVariable>> getTransactions(){
        return this.transactions;
    }
}