package datamining;

import java.util.*;
import modelling.*;

public class Apriori extends AbstractItemsetMiner{

    public Apriori(BooleanDatabase database){
        super(database);
    }

    public Set<Itemset> frequentSingletons(float freq){
        Set<Itemset> res = new HashSet<>();
        for (BooleanVariable item : database.getItems()){
            Set<BooleanVariable> singleton = new TreeSet<>(COMPARATOR);
            singleton.add(item);
            float f = frequency(singleton);
            if (f >= freq){
                res.add(new Itemset(singleton, f));
            }
        }
        return res;
    }

    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> x, SortedSet<BooleanVariable> y){
        int k = x.size();
        if (k == 0 || y.size() != k){
            return null;
        }
        List<BooleanVariable> a = new ArrayList<>(x);
        List<BooleanVariable> b = new ArrayList<>(y);
        for(int i = 0; i < k - 1; i++){
            if (!a.get(i).equals(b.get(i))){
                return null;
            }
        }
        if(a.get(k - 1).equals(b.get(k - 1))){
            return null;
        }
        SortedSet<BooleanVariable> res = new TreeSet<>(COMPARATOR);
        res.addAll(x);
        res.addAll(y);
        return res;
    }

    public static boolean allSubsetsFrequent(Set<BooleanVariable> items, Collection<SortedSet<BooleanVariable>> freq){
        for(BooleanVariable item : items){
            SortedSet<BooleanVariable> subset = new TreeSet<>(COMPARATOR);
            subset.addAll(items);
            subset.remove(item);
            if(!freq.contains(subset)){
                return false;
            }
        }
        return true;
    }

    @Override
    public Set<Itemset> extract(float freq) {
        Set<Itemset> res = new HashSet<>();
        Set<Itemset> singletons = frequentSingletons(freq);
        res.addAll(singletons);
        List<SortedSet<BooleanVariable>> level = new ArrayList<>();
        for(Itemset s : singletons){
            SortedSet<BooleanVariable> sorted = new TreeSet<>(COMPARATOR);
            sorted.addAll(s.getItems());
            level.add(sorted);
        }
        level.sort((s1, s2) -> COMPARATOR.compare(s1.first(), s2.first()));
        while(!level.isEmpty()){
            List<SortedSet<BooleanVariable>> next = new ArrayList<>();
            for(int i = 0; i < level.size(); i++){
                for(int j = i + 1; j < level.size(); j++){
                    SortedSet<BooleanVariable> candidate = combine(level.get(i), level.get(j));
                    if (candidate != null && allSubsetsFrequent(candidate, level)){
                        float f = frequency(candidate);
                        if (f >= freq) {
                            next.add(candidate);
                            res.add(new Itemset(candidate, f));
                        }
                    }
                }
            }
            level = next;
        }
        return res;
    }


}