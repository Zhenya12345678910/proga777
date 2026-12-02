package move;

import ru.ifmo.se.pokemon.*;

public final class Absorb extends SpecialMove {
    public Absorb() {
        super(Type.GRASS, 20, 1.0);
    }

    @Override
    protected void applySelfDamage(Pokemon att, double damage) {
        att.setMod(Stat.HP, (int) Math.round(-damage / 2));
    }

    @Override
    public String describe() {
        return "использует Absorb и поглощает здоровье противника";
    }
}