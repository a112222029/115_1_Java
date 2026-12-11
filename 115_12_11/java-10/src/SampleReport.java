// 第十週：用相同方法名稱 print 與不同參數型態實作方法過載。
public class SampleReport {
    // 共用報表：車或樣本盒都可使用，只顯示樣本數。
    public static void print(String label, SampleSource source) {
        print(label, source.getSamples());
    }

    // TODO 1：車輛詳報，額外顯示能源。
    public static void print(String label, Rover rover) {
        System.out.println(label + " 樣本數=" + rover.getSamples() + " 能源=" + rover.getEnergy());
    }

    // TODO 3：手動清點；共用格式集中在此處。
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }
    // 課後必做：單參數快速查詢，固定標籤轉交共用報表。
    public static void print(SampleSource source) {
        print("快速查詢", source);
    }
}
