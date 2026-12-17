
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

    // US-2：取餐
    public String pickupOrder(int number) {

        for (Order order : orders) {
            // 找到指定取餐號碼
            if (order.getNumber() == number) {
                // 檢查是否已經取餐
                if (order.isPickedUp()) {
                    return "拒絕：號碼 " + number + " 已取餐";
                }
                // 更新取餐狀態
                order.markPickedUp();
                return "成功：號碼 " + number
                        + " 取餐，"
                        + order.getDrink().getName()
                        + " " + order.getSize()
                        + " " + order.getTemperature();
            }
        }
        // 找不到取餐號碼
        return "拒絕：查無號碼 " + number;
    }


    // 提供 US-2、US-3 使用共同訂單資料
    public ArrayList<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    // US-3：查詢

    // 是不是同一位顧客（名字和身分都一樣）
    private boolean isSameCustomer(Order order, CustomerPolicy customer) {
        return order.getCustomer().getName().equals(customer.getName())
                && order.getCustomer().getClass() == customer.getClass();
    }

    // 找出全部未取的訂單
    public ArrayList<Order> getPendingOrders() {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (!order.isPickedUp()) {
                result.add(order);
            }
        }
        return result;
    }

    // 找出某位顧客未取的訂單
    public ArrayList<Order> getPendingOrders(CustomerPolicy customer) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (!order.isPickedUp() && isSameCustomer(order, customer)) {
                result.add(order);
            }
        }
        return result;
    }

    // 印出全部未取的訂單
    public void printPendingOrders() {
        System.out.println(buildListText(getPendingOrders()));
    }

    // 印出某位顧客未取的訂單
    public void printPendingOrders(CustomerPolicy customer) {
        System.out.println(buildListText(getPendingOrders(customer)));
    }

    // 把訂單清單變成文字
    public String buildListText(ArrayList<Order> list) {
        if (list.size() == 0) {
            return "目前沒有未取餐的飲料";
        }
        String text = "";
        for (int i = 0; i < list.size(); i++) {
            text = text + toListText(list.get(i));
            if (i < list.size() - 1) {
                text = text + "\n";   // 換行
            }
        }
        return text;
    }

    // 一筆訂單的文字，例如：#1 美式 中杯 冰｜小林（一般）｜60 元
    private String toListText(Order order) {
        return "#" + order.getNumber() + " "
                + order.getDrink().getName() + " "
                + order.getSize() + " "
                + order.getTemperature()
                + "｜" + order.getCustomer().getName()
                + "（" + order.getCustomer().getTypeName() + "）"
                + "｜" + order.getPrice() + " 元";
    }
}
