
public class AcceptanceCheck {

    public static void main(String[] args) {

        System.out.println("=== US-1 點餐功能驗收 ===");

        // 正式驗收條件
        ac11();
        ac12();
        ac13();

        // 補充規則檢查
        checkExtraRules();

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
