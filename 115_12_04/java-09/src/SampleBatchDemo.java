// 課後作業驗收：兩批不同正整數、零樣本、重複讀取。
public class SampleBatchDemo {
    public static void main(String[] args) {
        SampleBatch mixed = new SampleBatch(7, 11);
        SampleReport.print("兩批合計", mixed);

        SampleBatch empty = new SampleBatch(0, 0);
        SampleReport.print("空批次", empty);

        SampleReport.print("重讀確認", mixed);
    }
}
