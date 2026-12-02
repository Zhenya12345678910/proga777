package pokemon;
import ru.ifmo.se.pokemon.*;
import move.*;
public final class Celesteela extends Pokemon{
    public Celesteela(String name, int level){
        super(name, level);
        setType(Type.STEEL, Type.FLYING);
        setStats(97, 101, 103, 107, 101, 61);
        addMove(new RockSlide());
        addMove(new DoubleTeam());
        addMove(new Absorb());
        addMove(new MegaDrain());
    }
}