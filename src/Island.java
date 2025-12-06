/**
 *
 */

import java.util.ArrayList;
import java.util.List;

public class Island extends Placeable implements NotAlive{
    public final int radius;
    private final String name;

    private final List<Hill> hills = new ArrayList<>();
    public static final House house = new House(0, 0);

    public Island(String name, int radius) {
        super(0, 0);
        this.radius = radius;
        this.name = name;

        for (int i = 0; i < 5; i++) {
            double angle = Math.random() * 2 * Math.PI;
            double r = Math.random() * radius;
            int hillX = (int) (r * Math.cos(angle));
            int hillY = (int) (r * Math.sin(angle));
            int hillHeight = 5 + (int)(Math.random() * 20);
            hills.add(new Hill(hillX, hillY, hillHeight));
        }

//        for (Hill hill : hills) {
//            System.out.println("Hill at (" + hill.getX() + ", " + hill.getY() + ") with height " + hill.getHeight());
//        }
    }
    public Hill getViewHill (){
        return hills.get(0);
    }

    @Override
    public void setX(int x) {
        throw new CannotMoveException();
    }

    @Override
    public void setY(int y) {
        throw new CannotMoveException();
    }
}
