import java.util.List;

public class World implements Tickable, Runnable {
    static Island island = new Island("MyIsland", 100);
    static List<Ship> ships = List.of(new Ship(150,-180,"Англия", ShipType.SHIP,true), new Ship(150,200,"Англия",ShipType.BARCAS));
    Person person = new Person(5, 5);

    @Override
    public void tick() {
        person.tick();
        for (Ship ship : ships) {
            ship.tick();
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    record SeeResult(boolean ok, List<Ship> ships){

    }
    public static SeeResult seeForShips (Person person){
        assert person.hasTruba();
        assert person.isOnTheHill();
        boolean ok =person.hasTruba() && person.isOnTheHill();
        return new SeeResult(ok, ok? ships : List.of());

    }

    @Override
    public void run() {
        while (true) tick();
    }
}
