/**
 *
 */

import java.util.ArrayList;
import java.util.List;
//TODO: Me на другое
public class Person extends Placeable implements Alive, Tickable {
    public List<Item> items = new ArrayList<>();

    public Person(int x, int y) {
        super(x, y);
        items.add(new Ledder());
    }

    public boolean hasTruba() {
        for (Item i : items) {
            if (i.type == ItemType.TRUBA) {
                return true;
            }

        }
        return false;
    }

    private boolean placeLedder() {
        for (Item i : items) {
            if (i.type == ItemType.LEDDER) {
                items.remove(i);
                return true;
            }

        }
        return false;
    }
    public int getLenLedder(){
        for (Item item : items){
            if (item.type == ItemType.LEDDER){
                return item.lenItem();
            }
        }
        return 0;
    }
    @Override
    public void tick() {
        if (!hasTruba()) {
            this.setX(World.island.house.getX());
            this.setY(World.island.house.getY());
            System.out.println("Пришел домой за подзорной трубой");
            items.add(World.island.house.getItem(ItemType.TRUBA));
            return;
        }
        if (getX() != World.island.getViewHill().getX() || getY() != World.island.getViewHill().getY()){
            this.setX(World.island.getViewHill().getX());
            this.setY(World.island.getViewHill().getY());
            System.out.println("Подошел к холму");
            return;
        }
        if (!World.island.getViewHill().isHasLedder()) {
            if (placeLedder()) {
                World.island.getViewHill().setHasLedder(true);
                System.out.println("Приставил лестницу");

            } else {
                throw new RuntimeException("Не получилось поставить лестницу");

            }
            return;
        }
        if ((Hill.height >= getLenLedder()) && (!onTheHill)){
            onTheHill=true;
            System.out.println("Поднлся на холм");
        }
        if (!seen){
            seen = true;
            see();
        }



    }
    private boolean seen = false;
    private boolean onTheHill = false;

    public boolean isOnTheHill(){
        return onTheHill;
    }

    public void see(){
        if (!hasTruba()){
            throw new RuntimeException("Нет трубы");
        }
        if (!isOnTheHill()){
            throw new RuntimeException(" Не на холме");
        }

        World.SeeResult res = World.seeForShips(this);
        if (!res.ok()){
            System.out.println("Не получилосчь осмотреться");
            return;
        }
        System.out.println("Оглядывается");
        for (Ship s : res.ships()){
            System.out.print("Увидел "+ s.type);
            System.out.print(" под флагом " + s.flag);
            if (s.placeOnAnchor()){
                System.out.print(" на якоре");
            }
            System.out.print(", он стоит " + s.getSide() + " от острова");
            System.out.print(" в " + s.distanceHouseShip(World.island.house) + " милях от дома");
            System.out.println(" и в " + s.distanceCoastShip(World.island) + " милях от берега");
        }

    }

}
