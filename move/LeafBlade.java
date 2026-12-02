package move;

import ru.ifmo.se.pokemon.*;

public final class LeafBlade extends PhysicalMove {
    public LeafBlade() {
        super(Type.GRASS, 90, 100);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (att.getStat(Stat.SPEED) / 512.0 * 3.0 > Math.random()) {
            return 2.0;
        }
        return 1.0;
    }

    @Override
    public String describe() {
        return "использует Leaf Blade с повышенным шансом критического удара";
    }
}