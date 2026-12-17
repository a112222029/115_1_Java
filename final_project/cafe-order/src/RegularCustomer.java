
public class RegularCustomer implements CustomerPolicy {

    private String name;

    public RegularCustomer(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDiscount() {
        return 0;
    }

    @Override
    public int getMaxPendingCups() {
        return 3;
    }

    // 身分
    @Override
    public String getTypeName() {
        return "一般";
    }
}
