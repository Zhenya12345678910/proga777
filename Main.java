package lab2;

import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Pokemon ally1 = new Celesteela("Селестила", 1);
        Pokemon ally2 = new Pansage("Пансаж", 1);
        Pokemon ally3 = new Gallade("Галлейд", 1);

        Pokemon foe1 = new Simisage("Симисаж", 1);
        Pokemon foe2 = new Ralts("Ральтс", 1);
        Pokemon foe3 = new Kirlia("Кирлия", 1);

        b.addAlly(ally1);
        b.addAlly(ally2);
        b.addAlly(ally3);

        b.addFoe(foe1);
        b.addFoe(foe2);
        b.addFoe(foe3);

        b.go();
    }
}
