// 樣本盒獨立保存樣本數；它不是探測車。
public class SampleTray implements SampleSource {
    private final int samples;

    public SampleTray(int samples) {
        this.samples = samples;
    }

    @Override
    public int getSamples() {
        return samples;
    }
}
