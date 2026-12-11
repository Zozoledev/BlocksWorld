package datamining;

import java.util.*;
import modelling.*;

public class AssociationRule {

    private Set<BooleanVariable> premisse;
    private Set<BooleanVariable> conclusion;
    private float freq;
    private float conf;

    public AssociationRule(Set<BooleanVariable> premisse, Set<BooleanVariable> conclusion, float freq, float conf){
        this.premisse = premisse;
        this.conclusion = conclusion;
        this.freq = freq;
        this.conf = conf;
    }

    public Set<BooleanVariable> getPremise(){
        return this.premisse;
    }

    public Set<BooleanVariable> getConclusion(){
        return this.conclusion;
    }

    public float getFrequency(){
        return this.freq;
    }

    public float getConfidence(){
        return this.conf;
    }

    @Override
    public String toString(){
        return premisse.toString() + "  ->  " + conclusion.toString() + " (fréquence : " + freq + ", confiance :" + conf + ")";
    }

}
