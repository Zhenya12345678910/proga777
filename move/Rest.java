package move;
import ru.ifmo.se.pokemon.*;
public final class Rest extends StatusMove{
    public Rest(){
        super(Type.PSYCHIC, 0, 100);
    }
    @Override protected void applySelfEffects(Pokemon p){
        p.restore();
        Effect sleepEffect = new Effect().condition(Status.SLEEP).turns(2);
        p.setCondition(sleepEffect);
    }
    @Override public String describe(){
        return "использует Rest, засыпает и полностью восстанавливает силы";
        
    }
}