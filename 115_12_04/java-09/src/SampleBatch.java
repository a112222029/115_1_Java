// 兩批樣本的合計來源；數量由建構契約限定在 0～100。
public class SampleBatch implements SampleSource {
    private final int firstCount;
    private final int secondCount;

    public SampleBatch(int firstCount, int secondCount) {
        this.firstCount = firstCount;
        this.secondCount = secondCount;
    }

    @Override
    public int getSamples() {
        return firstCount + secondCount;
    }
}
