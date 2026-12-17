
public class MemberCustomer implements CustomerPolicy {

    private String name;

    public MemberCustomer(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDiscount() {
        return 5;
    }

    @Override
    public int getMaxPendingCups() {
        return 5;
    }

    // 身分
    @Override
    public String getTypeName() {
        return "會員";
    }
}
