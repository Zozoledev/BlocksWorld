package blocksworld;

import modelling.BooleanVariable;
import modelling.Variable;

import java.util.*;

public class BlocksWorldBooleanVariable {
    private int nBlock;
    private int mPiles;
    private Map<String, BooleanVariable> testrapid; //creation dune table de hachage car + rapide a trouve et je les adores

    public BlocksWorldBooleanVariable(int nBlock, int mPiles){
        this.nBlock = nBlock;
        this.mPiles = mPiles;
        this.testrapid = new HashMap<>();
        //précalcul
        //création des fixed
        for(int i = 0; i < nBlock; i++ ){
            String nom = "fixed_" + i;
            testrapid.put(nom, new BooleanVariable(nom));
        }

        //création des free
        for(int i = 0; i < mPiles; i++){
            String nom = "free_" + i;
            testrapid.put(nom,new  BooleanVariable(nom));
        }

        //création des on
        for(int b = 0; b < nBlock; b++){
            for(int bPrime=0; bPrime < nBlock; bPrime++){
                if(b != bPrime){
                    String nom = "on_" + b + "_" + bPrime;
                    testrapid.put(nom, new BooleanVariable(nom));
                }

            }
        }

        //création des ontable
        for(int b = 0; b < nBlock; b++){
            for(int p = 0; p < mPiles; p++){
                String nom = "ontable_" + b + "_" + p;
                testrapid.put(nom, new BooleanVariable(nom));
            }
        }
    }

    // UNIQUEMET UTILISABLE PAR GET INSTANCE GENRE CETAIT PAS DEMANDE CEST POUR AIDER C + FACILE AU CAS OU
    private BooleanVariable getFixed(int b){
        return testrapid.get("fixed_" + b);
    }

    private BooleanVariable getOnTable(int b, int p){
        return testrapid.get("ontable_" + b + "_" + p);
    }

    private BooleanVariable getOn(int b, int bPrime){
        return testrapid.get("on_" + b + "_" + bPrime);
    }

    private BooleanVariable getFree(int p){
        return testrapid.get("free_" + p);
    }


    // FONCTION DEMANDER
    public Set<BooleanVariable> getAllBooleanVariables(){
        return new HashSet<>(testrapid.values());
    }

    public Set<BooleanVariable> getInstance(List<List<Integer>> state){
        Set<BooleanVariable> instance = new HashSet<>();
        for(int p = 0; p < this.mPiles; p++){
            if(p >= state.size() || state.get(p).isEmpty()){ //la pile est libre alors
                instance.add(getFree(p));
            }else {
                List<Integer> pile = state.get(p);
                for(int i = 0; i < pile.size(); i++){
                    Integer b = pile.get(i);
                    if(i == 0){//le bloc est sur la tables
                        instance.add(getOnTable(b, p));
                    }else{//le bloc est sur un autre bloc
                        instance.add(getOn(b, pile.get(i-1)));
                    }
                    if(i < pile.size() - 1){//le bloc n'est pas tout en haut de la pile
                        instance.add(getFixed(b));
                    }
                }
            }
        }
        return instance;
    }


}

