
public class Latte extends Drink {

    public Latte() {
        super("拿鐵");
    }

    @Override
    public int getMediumPrice() {
        return 80;
    }

    @Override
    public int getLargeExtra() {
        return 15;
    }
}
