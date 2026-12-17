
public interface CustomerPolicy {

    String getName();

    int getDiscount();

    int getMaxPendingCups();

    // 身分：一般或會員
    String getTypeName();
}
