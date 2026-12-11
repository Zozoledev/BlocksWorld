package datamining;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modelling.*;

public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {
    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }


    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> ensembleItems){
        Set<Set<BooleanVariable>> res = new HashSet<>();
        Set<BooleanVariable> ensembleVide = new HashSet<>();
        res.add(ensembleVide);

        //on construit plusisuers fois le sous-ensemble
        for(BooleanVariable items : ensembleItems){
            Set<Set<BooleanVariable>> nouveaux = new HashSet<>(); //pour eviter ConcurrentModificationException
            //on parcourt les sous-ensembles déjà construit + on crée une copie à laquelle l"item courant est ajoutée
            for(Set<BooleanVariable> s : res){
                Set<BooleanVariable> copy = new HashSet<>(s);
                copy.add(items);
                nouveaux.add(copy);
            }
            res.addAll(nouveaux);
        }
        res.remove(ensembleVide);
        res.remove(ensembleItems);
        return res;
    }

    @Override
    public Set<AssociationRule> extract(float minFreq, float minConf) {
        Apriori apriori = new Apriori(super.getDatabase());
        Set<Itemset> ensembleItemset = apriori.extract(minFreq);
        Set<AssociationRule> regles = new HashSet<>();
        //on parcours chaque itemset fréquent pour former les regles
        for(Itemset itemset : ensembleItemset){
            Set<BooleanVariable> items = itemset.getItems();
            float frequence = itemset.getFrequency();
            Set<Set<BooleanVariable>> ensemblePremises = BruteForceAssociationRuleMiner.allCandidatePremises(items);
            //la conclusion est le reste de l'itemset
            for(Set<BooleanVariable> premises : ensemblePremises){
                Set<BooleanVariable> conclusion = new HashSet<>(items);
                conclusion.removeAll(premises);
                float confiance = AbstractAssociationRuleMiner.confidence(premises, conclusion, ensembleItemset);
                if(confiance >= minConf){
                    regles.add(new AssociationRule(premises, conclusion, frequence, confiance));
                }
            }
        }
        return regles;
    }
}
