/**
 *
 */
public class Item implements NotAlive {
    final ItemType type;
    public Item (ItemType type){
        this.type = type;
    }
    public int lenItem(){
        if (this.type == ItemType.LEDDER){
            return (int) 2;
        }
        return 0;
    }

}
