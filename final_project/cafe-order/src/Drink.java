public abstract class Drink {
    private String name;

    public Drink(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getMediumPrice();

    public abstract int getLargeExtra();

    public int calculatePrice(String size) {
        if (size.equals("大杯")) {
            return getMediumPrice() + getLargeExtra();
        }
        return getMediumPrice();
    }

    public boolean canMake(String temperature) {
        return temperature.equals("冰") ||
                temperature.equals("熱");
    }
}