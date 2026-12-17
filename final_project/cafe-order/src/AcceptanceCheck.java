
import java.util.ArrayList;

public class AcceptanceCheck {

    public static void main(String[] args) {

        System.out.println("=== US-1 點餐功能驗收 ===");

        // 正式驗收條件
        ac11();
        ac12();
        ac13();

        // 補充規則檢查
        checkExtraRules();

        System.out.println("=== US-2 取餐功能驗收 ===");

        ac21();
        ac22();
        ac23();

        System.out.println("=== US-3 查詢功能驗收 ===");

        ac31();
        ac32();
        ac33();

        // 補充檢查：與 US-2 取餐整合
        checkPickedUpNotListed();

        System.out.println("=== 驗收結束 ===");
    }

    // AC-1.1：一般客人點中杯冰美式
    public static void ac11() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        String result = system.placeOrder(
                lin, "美式", "中杯", "冰");

        check("AC-1.1", result,
                "成功：取餐號碼 1，美式 中杯 冰，60 元");
    }

    // AC-1.2：已有 1 號訂單，會員點大杯熱拿鐵
    public static void ac12() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");
        CustomerPolicy wang = new MemberCustomer("王小美");

        // 建立前提：已有 1 號訂單
        system.placeOrder(lin, "美式", "中杯", "冰");

        String result = system.placeOrder(
                wang, "拿鐵", "大杯", "熱");

        check("AC-1.2", result,
                "成功：取餐號碼 2，拿鐵 大杯 熱，90 元");
    }

    // AC-1.3：熱特調拒絕，且不能消耗號碼
    public static void ac13() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        String rejected = system.placeOrder(
                lin, "特調", "中杯", "熱");

        check("AC-1.3 拒絕訊息", rejected,
                "拒絕：特調 只能做冰的");

        String afterRejected = system.placeOrder(
                lin, "美式", "中杯", "冰");

        check("AC-1.3 號碼不跳號", afterRejected,
                "成功：取餐號碼 1，美式 中杯 冰，60 元");
    }

    // R4、R7、R8：補充規則驗收
    public static void checkExtraRules() {

        CafeSystem system3 = new CafeSystem();
        CustomerPolicy lin2 = new RegularCustomer("小林");

        // R4：一般客人最多 3 杯未取餐
        system3.placeOrder(lin2, "美式", "中杯", "冰");
        system3.placeOrder(lin2, "拿鐵", "中杯", "熱");
        system3.placeOrder(lin2, "特調", "中杯", "冰");

        String overLimit = system3.placeOrder(
                lin2, "美式", "中杯", "冰");

        check("R4 一般客人杯數上限", overLimit,
                "拒絕：未取餐杯數已達上限");

        // R7：飲料不存在優先於杯數上限
        String invalidDrink = system3.placeOrder(
                lin2, "不存在的飲料", "中杯", "熱");

        check("R7 飲料不存在優先", invalidDrink,
                "拒絕：沒有這種飲料");

        // R7：熱特調優先於杯數上限
        String invalidTemperature = system3.placeOrder(
                lin2, "特調", "中杯", "熱");

        check("R7 熱特調優先", invalidTemperature,
                "拒絕：特調 只能做冰的");

        // R8：被拒絕後，訂單數量不變
        check("R8 拒絕後訂單不變",
                String.valueOf(system3.getOrders().size()),
                "3");

        // R8：被拒絕後，號碼不跳號
        CustomerPolicy wang2 = new MemberCustomer("王小美");

        String nextOrder = system3.placeOrder(
                wang2, "美式", "中杯", "冰");

        check("R8 拒絕後號碼不跳號", nextOrder,
                "成功：取餐號碼 4，美式 中杯 冰，55 元");

        // R4：會員最多 5 杯未取餐
        CafeSystem system4 = new CafeSystem();
        CustomerPolicy member = new MemberCustomer("王小美");

        for (int i = 0; i < 5; i++) {
            system4.placeOrder(member, "美式", "中杯", "冰");
        }

        String memberOverLimit = system4.placeOrder(
                member, "美式", "中杯", "冰");

        check("R4 會員杯數上限", memberOverLimit,
                "拒絕：未取餐杯數已達上限");
    }


    // AC-2.1：小林成功取餐，未取杯數變為 0
    public static void ac21() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        system.placeOrder(lin, "美式", "中杯", "冰");

        String result = system.pickupOrder(1);

        check("AC-2.1 取餐成功", result,
                "成功：號碼 1 取餐，美式 中杯 冰");

        
        int pendingCount = 0;

        for (Order order : system.getOrders()) {
            if (order.getCustomer().getName().equals("小林")
                    && !order.isPickedUp()) {
                pendingCount++;
            }
        }

        check("AC-2.1 未取杯數變為 0",
                String.valueOf(pendingCount),
                "0");
            }

    // AC-2.2：拒絕重複取餐
    public static void ac22() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        system.placeOrder(lin, "美式", "中杯", "冰");

        system.pickupOrder(1);

        String result = system.pickupOrder(1);

        check("AC-2.2 拒絕重複取餐", result,
                "拒絕：號碼 1 已取餐");

        check("AC-2.2 訂單狀態不變",
                String.valueOf(system.getOrders().get(0).isPickedUp()),
                "true");
    }

    // AC-2.3：拒絕不存在的取餐號碼
    public static void ac23() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        system.placeOrder(lin, "美式", "中杯", "冰");
        system.placeOrder(lin, "拿鐵", "中杯", "熱");

        int originalSize = system.getOrders().size();

        String result = system.pickupOrder(9);

        check("AC-2.3 拒絕不存在號碼", result,
                "拒絕：查無號碼 9");

        check("AC-2.3 訂單資料不變",
                String.valueOf(system.getOrders().size()),
                String.valueOf(originalSize));
    }

    // AC-3.1：查全部，列出 2 筆
    public static void ac31() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");
        CustomerPolicy wang = new MemberCustomer("王小美");

        // 先點 2 杯
        system.placeOrder(lin, "美式", "中杯", "冰");
        system.placeOrder(wang, "拿鐵", "大杯", "熱");

        ArrayList<Order> pending = system.getPendingOrders();

        check("AC-3.1 列出筆數",
                String.valueOf(pending.size()), "2");

        check("AC-3.1 清單內容與順序",
                system.buildListText(pending),
                "#1 美式 中杯 冰｜小林（一般）｜60 元\n"
                        + "#2 拿鐵 大杯 熱｜王小美（會員）｜90 元");
    }

    // AC-3.2：查小林，只列出小林的 2 筆
    public static void ac32() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");
        CustomerPolicy wang = new MemberCustomer("王小美");

        // 小林點 2 杯，王小美點 1 杯
        system.placeOrder(lin, "美式", "中杯", "冰");
        system.placeOrder(wang, "拿鐵", "大杯", "熱");
        system.placeOrder(lin, "拿鐵", "中杯", "冰");

        ArrayList<Order> pending = system.getPendingOrders(lin);

        check("AC-3.2 列出筆數",
                String.valueOf(pending.size()), "2");

        check("AC-3.2 只列出小林",
                system.buildListText(pending),
                "#1 美式 中杯 冰｜小林（一般）｜60 元\n"
                        + "#3 拿鐵 中杯 冰｜小林（一般）｜80 元");
    }

    // AC-3.3：沒有未取飲料時的訊息
    public static void ac33() {

        // 情況 1：完全沒有訂單
        CafeSystem system = new CafeSystem();

        check("AC-3.3 無未取飲料訊息",
                system.buildListText(system.getPendingOrders()),
                "目前沒有未取餐的飲料");

        // 情況 2：有訂單，但全部都已取餐
        CafeSystem system2 = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        system2.placeOrder(lin, "美式", "中杯", "冰");
        system2.pickupOrder(1);

        check("AC-3.3 全部取餐後無未取飲料",
                system2.buildListText(system2.getPendingOrders()),
                "目前沒有未取餐的飲料");
    }

    // 補充檢查（spec 4.1）：已完成取餐的飲料不出現在未取清單
    public static void checkPickedUpNotListed() {

        CafeSystem system = new CafeSystem();
        CustomerPolicy lin = new RegularCustomer("小林");

        system.placeOrder(lin, "美式", "中杯", "冰");
        system.placeOrder(lin, "拿鐵", "中杯", "熱");

        // 用 US-2 的取餐方法取走號碼 1
        system.pickupOrder(1);

        check("US-3 補充 已取餐不列出",
                system.buildListText(system.getPendingOrders()),
                "#2 拿鐵 中杯 熱｜小林（一般）｜80 元");
    }

    // 比對預期結果與實際結果
    public static void check(String name,
                             String actual,
                             String expected) {

        if (expected.equals(actual)) {
            System.out.println("[PASS] " + name);
        } else {
            System.out.println("[FAIL] " + name);
            System.out.println("預期：" + expected);
            System.out.println("實際：" + actual);
        }
    }
}
