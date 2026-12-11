// 不同樣本來源遵守同一個唯讀契約。
public interface SampleSource {
    // 回傳非負樣本數，讀取不改變資料。
    int getSamples();
}
