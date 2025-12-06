/**
 *
 */

import java.util.ArrayList;
import java.util.List;

public final class House extends Placeable implements NotAlive {
    List<Item> items = new ArrayList<>();

    public House(int x, int y) {
        super(x, y);
        items.add( new Truba());
        items.add( new Ledder());

    }

    public Item getItem(ItemType type) {
        for (int j = 0, itemsSize = items.size(); j < itemsSize; j++) {
            Item i = items.get(j);
            if (i.type == type) {
                items.remove(j);
                return i;

            }
        }
        throw new RuntimeException("Предмета нет в доме");
    }
}
