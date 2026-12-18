public class Main {

    public static void main(String[] args) {

        // 建立系統與顧客
        CafeSystem cafe = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");
        CustomerPolicy wang = new MemberCustomer("王小美");

        // 1. 點餐
        System.out.println("=== 1. 點餐 ===");

        System.out.println(
                cafe.placeOrder(lin, "美式", "中杯", "冰")
        );

        System.out.println(
                cafe.placeOrder(wang, "拿鐵", "大杯", "熱")
        );

        // 測試特調不能做熱飲
        System.out.println(
                cafe.placeOrder(lin, "特調", "中杯", "熱")
        );

        // 2. 查詢全部未取餐飲料
        System.out.println("\n=== 2. 查詢全部未取餐 ===");
        cafe.printPendingOrders();

        // 3. 取餐
        System.out.println("\n=== 3. 取餐 ===");

        System.out.println(cafe.pickupOrder(1));

        // 測試同一筆訂單不能重複取餐
        System.out.println(cafe.pickupOrder(1));

        // 4. 取餐後再次查詢
        System.out.println("\n=== 4. 再次查詢未取餐 ===");
        cafe.printPendingOrders();

        // 5. 查詢指定顧客
        System.out.println("\n=== 5. 查詢王小美的未取餐 ===");
        cafe.printPendingOrders(wang);
    }
}