
public class Order {

    private int number;
    private CustomerPolicy customer;
    private Drink drink;
    private String size;
    private String temperature;
    private int price;
    private boolean pickedUp;

    public Order(int number, CustomerPolicy customer,
                 Drink drink, String size,
                 String temperature, int price) {

        this.number = number;
        this.customer = customer;
        this.drink = drink;
        this.size = size;
        this.temperature = temperature;
        this.price = price;
        this.pickedUp = false;
    }

    public int getNumber() {
        return number;
    }

    public CustomerPolicy getCustomer() {
        return customer;
    }

    public Drink getDrink() {
        return drink;
    }

    public String getSize() {
        return size;
    }

    public String getTemperature() {
        return temperature;
    }

    public int getPrice() {
        return price;
    }

    public boolean isPickedUp() {
        return pickedUp;
    }

    public void markPickedUp() {
        pickedUp = true;
    }
}
