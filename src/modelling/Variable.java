package modelling;
import java.util.Set;
import java.util.Objects;

public class Variable{

    private String name;
    private Set<Object> domaine;

    public Variable(String name,Set<Object> domaine){
        this.name = name;
        this.domaine = domaine;
    }

    @Override
    public boolean equals(Object o){
        if(o instanceof Variable){
            Variable v = (Variable) o;
            return this.name.equals(v.getName());
        }
        return false;
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }

    public String getName(){
        return this.name;
    }

    public Set<Object> getDomain() {
        return this.domaine;
    }

    @Override
    public String toString() {
        return getName();
    }
}