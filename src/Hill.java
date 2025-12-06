/**
 *
 */
public class Hill extends Placeable implements NotAlive {
    public static  int height;

    public Hill(int x, int y, int height) {
        super(x, y);
        this.height = height;
    }

    //пройтись по коду и действительно ли я соблюдаю solid. пройтись по принцимам stupid. сделатьб более разиьбто на разные куски кода пытается забраться но неспел и увидел заранее корабль.
    //сравнитт высоту холма и лестницу, добавить action оторый будет описывать действия персонажа и причина + забирается на лестницу

    private boolean hasLedder = false;

    @Override
    public void setX(int x) {
        throw new CannotMoveException();
    }

    @Override
    public void setY(int y) {
        throw new CannotMoveException();
    }

    public int getHeight() {
        return height;
    }

    public boolean isHasLedder() {
        return hasLedder;
    }

    public void setHasLedder(boolean hasLedder) {
        this.hasLedder = hasLedder;
    }
}
