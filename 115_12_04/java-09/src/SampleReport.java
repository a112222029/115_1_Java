// 報表只依賴 SampleSource 的樣本讀取能力。
public class SampleReport {
    public static void print(String label, SampleSource source) {
        System.out.println(label + " 樣本數=" + source.getSamples());
    }
}
