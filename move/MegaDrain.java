package move;
import ru.ifmo.se.pokemon.*;
public final class MegaDrain extends SpecialMove{
    public MegaDrain(){
        super(Type.GRASS, 40, 100);
    }
    @Override protected void applySelfDamage(Pokemon att, double damage){
        att.setMod(Stat.HP, (int) Math.round(-damage / 2.0));
    }
    @Override public String describe(){
        return "использует Mega Drain и поглощает здоровье";
    }
}