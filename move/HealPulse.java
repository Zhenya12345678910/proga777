package move;
import ru.ifmo.se.pokemon.*;
public final class HealPulse extends StatusMove{
    public HealPulse(){
        super(Type.PSYCHIC,0, 100);
        
    }
    @Override 
    protected void applyOppEffects(Pokemon p){
        int healAmount = (int) Math.round(p.getStat(Stat.HP) / 2.0);
        p.setMod(Stat.HP, -healAmount);     
    }
    @Override
    protected String describe(){
        return "использует Heal Pulse и востанавливает здоровье цели";
    }
}