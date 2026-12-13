
public class SpecialDrink extends Drink {

    public SpecialDrink() {
        super("特調");
    }

    @Override
    public int getMediumPrice() {
        return 120;
    }

    @Override
    public int getLargeExtra() {
        return 20;
    }

    @Override
    public boolean canMake(String temperature) {
        return temperature.equals("冰");
    }
}
