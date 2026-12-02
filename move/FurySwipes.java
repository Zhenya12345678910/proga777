package move;
import ru.ifmo.se.pokemon.*;
public final class FurySwipes extends PhysicalMove{
    public FurySwipes(){
        super(Type.NORMAL, 18, 80, 0, getHits());
    }
    private static int getHits() {
        double r = Math.random();
        if (r < 0.375) return 2;
        if (r < 0.750) return 3;
        if (r < 0.875) return 4;
        return 5;
    }

    @Override
    protected String describe(){
        return "использует Fury Swipes";
    }
}