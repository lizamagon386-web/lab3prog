/**
 *
 */
public class Ship extends Placeable implements Tickable, NotAlive {
    protected final WorldSide side;
    public final String flag;


    public Ship(int x, int y, String flag, ShipType type) {
        super(x, y);
        this.flag = flag;
        this.side = WorldSide.East;
        this.type =type;
    }
    public Ship(int x, int y, String flag, ShipType type, boolean anchor) {
        super(x, y);
        this.flag = flag;
        this.onTheAnchor = anchor;
        this.side = WorldSide.East;
        this.type =type;
    }

    public WorldSide getSide() {
        int r = this.distanceHouseShip(World.island.house);
        double sin = (double) getX() /r;
        double cos = (double) getY() /r;
        double angle = Math.acos(cos);
        if (sin<0){
            angle+=(Math.PI - angle)*2;
        }
        if (angle>=Math.PI/8 && angle<3*Math.PI/8) return WorldSide.NorthEast;
        if (angle>=3*Math.PI/8 && angle<5*Math.PI/8) return WorldSide.East;
        if (angle>=5*Math.PI/8 && angle<7*Math.PI/8) return WorldSide.SouthEast;
        if (angle>=7*Math.PI/8 && angle<9*Math.PI/8) return WorldSide.South;
        if (angle>=9*Math.PI/8 && angle<11*Math.PI/8) return WorldSide.SouthWest;
        if (angle>=11*Math.PI/8 && angle<13*Math.PI/8) return WorldSide.West;
        if (angle>=13*Math.PI/8 && angle<15*Math.PI/8) return WorldSide.NorthWest;
        return WorldSide.North;
    }
    public final ShipType type;

    private boolean onTheAnchor = false;

    public void raiseAnchor(){
        this.onTheAnchor = false;
    }
    public boolean placeOnAnchor(){
        return onTheAnchor;


    }

    public int distanceHouseShip(House house){
        int dx = this.getX() - house.getX();
        int dy = this.getY() - house.getY();
        return (int) Math.sqrt(dx * dx + dy * dy);
    }
    public int distanceCoastShip(Island island){
        int dx =this.getX() - island.getX();
        int dy =this.getY() - island.getY();
        double distanceToCenter = Math.sqrt(dx * dx + dy * dy);
        return (int) (distanceToCenter - island.radius);
    }
    @Override
    public void tick() {
    }
}
