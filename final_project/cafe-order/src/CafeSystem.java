
import java.util.ArrayList;

public class CafeSystem {


    private ArrayList<Order> orders;
    private ArrayList<Drink> menu;
    private int nextNumber;



    public CafeSystem() {
        orders = new ArrayList<>();
        menu = new ArrayList<>();

        menu.add(new Americano());
        menu.add(new Latte());
        menu.add(new SpecialDrink());

        nextNumber = 1;
    }

    // US-1：點餐
    public String placeOrder(CustomerPolicy customer,
                             String drinkName,
                             String size,
                             String temperature) {

        // R7：先檢查飲料是否存在
        Drink drink = createDrink(drinkName);

        if (drink == null) {
            return "拒絕：沒有這種飲料";
        }

        // R7：再檢查特調是否點熱飲
        if (temperature.equals("熱") &&
                !drink.canMake(temperature)) {
            return "拒絕：特調 只能做冰的";
        }

        // R7：最後檢查未取餐杯數上限
        if (countPendingOrders(customer)
                >= customer.getMaxPendingCups()) {
            return "拒絕：未取餐杯數已達上限";
        }

        // 輸入範圍檢查
        if (!size.equals("中杯") &&
                !size.equals("大杯")) {
            return "拒絕：杯型錯誤";
        }

        if (!temperature.equals("冰") &&
                !temperature.equals("熱")) {
            return "拒絕：溫度錯誤";
        }

        // R5：計算金額
        int price = drink.calculatePrice(size)
                - customer.getDiscount();

        // R6：只有成功點餐才分配號碼
        Order order = new Order(
                nextNumber, customer, drink,
                size, temperature, price
        );

        orders.add(order);
        nextNumber++;

        return "成功：取餐號碼 " + order.getNumber()
                + "，" + drink.getName()
                + " " + size
                + " " + temperature
                + "，" + price + " 元";
    }

    // 根據名稱建立飲料

    private Drink createDrink(String name) {

        for (Drink drink : menu) {
            if (drink.getName().equals(name)) {
                return drink;
            }
        }

        return null;
    }


    // 計算指定顧客尚未取餐的杯數
    private int countPendingOrders(CustomerPolicy customer) {
        int count = 0;

        for (Order order : orders) {
            if (order.getCustomer().getName()
                    .equals(customer.getName())
                    && order.getCustomer().getClass()
                    == customer.getClass()
                    && !order.isPickedUp()) {
                count++;
            }
        }

        return count;
    }

    // 提供 US-2、US-3 使用共同訂單資料
    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }
}
