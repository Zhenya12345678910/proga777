package move;
import ru.ifmo.se.pokemon.*;
public final class Confusion extends SpecialMove{
    public Confusion(){
        super(Type.PSYCHIC,50,100);
    }
    @Override 
    protected void applyOppEffects(Pokemon p){
        if (Math.random() <= 0.1){
            p.confuse();
        }
    }
    @Override 
    protected String describe(){
        return "используется Confusion";
    }
}