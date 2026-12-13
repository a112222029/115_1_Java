
public class Americano extends Drink {

    public Americano() {
        super("美式");
    }

    @Override
    public int getMediumPrice() {
        return 60;
    }

    @Override
    public int getLargeExtra() {
        return 10;
    }
}