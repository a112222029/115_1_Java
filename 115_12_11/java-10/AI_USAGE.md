# 物件導向程式設計｜第十週 AI 使用紀錄

**課程日期：** 2026 年 12 月 11 日  
**主題：** 方法過載、報表重構與 AI 程式審查

## 一、AI 協作目的與原則

本週在老師 `week10/starter` 的基礎上完成報表過載與課後快速查詢。使用 AI 的目的主要是協助整理 TODO 的實作、分析方法簽名選擇、設計反例及檢查錯誤程式，而非另行建立一套與教材不同的 Rover 系統。

採用的判斷原則是：**先以教材規格決定預期結果，再檢查 AI 產生的程式與執行輸出。** 過載方法的輸出格式、既有入口是否受影響，以及錯誤修正後能否通過同一案例，是本次採納建議的主要依據。

## 二、使用與採納紀錄

| 使用階段 | 向 AI 提出的需求摘要 | AI 協助內容 | 採納、調整與驗證依據 |
| --- | --- | --- | --- |
| 課堂 TODO 1～4 | 以 Week 10 的 starter 為基礎，補完必要的報表過載與示範入口，不重做前週 Rover 系統。 | 協助完成 `src/SampleReport.java`、`SampleReportDemo.java`、`SampleOverloadDemo.java`，並依老師預期整理六行輸出。 | 採用對應老師要求的三支修改版；其餘既有類別沿用 starter。`SampleOverloadDemo` 在 IntelliJ JDK 22 執行後，六行結果與預期一致。 |
| 課後快速查詢 | 新增只有一個參數的 `print(SampleSource)`，固定標籤並測試零樣本。 | 協助補上轉交方法及 `src/QuickQueryDemo.java`。 | 使用共用摘要方法，避免重複格式邏輯。IntelliJ JDK 22 輸出 `快速查詢 樣本數=6`、`快速查詢 樣本數=0`，均符合預期。 |
| 回歸驗收 | 檢查新增過載是否影響舊報表與既有探測車任務。 | 協助整理並在獨立 OpenJDK 21 環境執行各個入口，彙整預期與輸出。 | 以三行舊報表、六行過載報表、雙車任務結果及原有測試相互比對，確認新增方法未破壞原功能。 |
| 邊界反例 | 檢查 `SampleTray` 的輸出是否使用實際資料，而非寫死示範數字。 | 在隔離副本以 `SampleTray(9)` 取代示範的 `SampleTray(4)`，執行相同報表入口。 | 第三行由 4 改為 9，與預測一致；此測試不改動正式版示範資料。 |
| 模擬 AI 錯誤審查 | 檢查教師提供的錯誤報表是否違反 `SampleSource` 共用格式。 | 協助重現、分析 `instanceof Rover` 分支造成的轉型轉交，並進行最小修正及同案例重測。 | **拒絕**把 `SampleSource` 強制改成 `Rover` 詳報的設計；修正後第二行回復只顯示樣本數，六行輸出符合規格。 |
| 文件彙整 | 將實作範圍、測試證據及 AI 判斷整理為可追溯的課程文件。 | 協助整理 `LAB_REPORT.md` 與本檔的紀錄結構。 | 以實際可核對的程式與執行結果為準，保留錯誤原因、修正前後差異及驗收結論。 |

## 三、教師模擬 AI 錯誤分析（D 段）

本段使用的是教材 `week10/ai/SampleReport.java` 所提供的**教師設計之模擬 AI 錯誤程式**，不是另一段真實 AI 對話。

### 3.1 需求與預測

依本週規格：

- `print(String, Rover)`：車輛詳報，顯示樣本數與能源。
- `print(String, SampleSource)`：共用摘要，只顯示樣本數。
- `print(String, int)`：手動清點，只顯示樣本數。

因此，同一台 `HeavyRover` 若分別由 `Rover rover` 和 `SampleSource source` 傳入，預測前兩行應是：

```text
重型探測車 樣本數=6 能源=8
重型探測車 樣本數=6
```

### 3.2 錯誤重現與定位

模擬 AI 版本在 `print(String, SampleSource)` 內判斷 `source instanceof Rover`，再呼叫 `print(label, (Rover) source)`。這段寫法在 Java 語法上成立，但讓共用摘要被改成詳報。

重現時第二行輸出變成：

```text
重型探測車 樣本數=6 能源=8
```

**原因判斷：** 呼叫端傳入的 `source` 宣告為 `SampleSource`，原本選到共用版；進入方法後卻被再次轉型、轉交到 `Rover` 版，導致不符合「共用報表不印能源」的契約。

### 3.3 採納判斷與最小修正

不採納模擬 AI 的額外轉型設計。保留既有方法簽名，只將共用版改回：

```java
public static void print(String label, SampleSource source) {
    print(label, source.getSamples());
}
```

在獨立測試副本重新編譯、執行**相同的** `SampleOverloadDemo` 後，第二行恢復 `重型探測車 樣本數=6`，六行輸出符合規格；另以 `SampleReportDemo` 確認舊入口仍只有三行摘要。

本案例說明：程式是否可編譯，與程式是否符合需求是兩件事。AI 的建議必須透過規格、預測輸出和回歸測試決定採納與否。

## 四、其他測試與檢查紀錄

| 項目 | 驗證重點 | 結果 |
| --- | --- | --- |
| `SampleReportDemo` | 新增 `Rover` 過載後，保留共用報表三行格式 | PASS |
| `SampleOverloadDemo` | 相同重型車的兩種參考、樣本盒、空盒及兩筆整數 | 六行符合預期 |
| `QuickQueryDemo` | 單參數查詢，含零樣本 | 兩行符合預期 |
| `CompareMissions` | Rover 系統既有任務不受報表修改影響 | 一般車及重型車均成功 |
| `HeavyRoverTry` | 重型車原有功能 | 15/15 相符 |
| 反例 `SampleTray(9)` | 實際樣本數變更時，輸出同步更新 | PASS |
| 模擬 AI 最小修正 | 修正前第二行多能源；修正後依規格輸出 | PASS |

**紀錄來源：** `SampleOverloadDemo` 與 `QuickQueryDemo` 的結果來自 IntelliJ（JDK 22）執行紀錄；其他入口、反例及教師模擬錯誤比對，來自 AI 協作環境中使用 OpenJDK 21 完成的獨立編譯與執行。文件沒有將 AI 協作環境的操作記作 IntelliJ 操作。

## 五、學習整理

本週最有幫助的觀察是：即使沒有修改舊程式，只要新增更具體的 `print(String, Rover)`，原本的呼叫就可能改選另一個過載，因此需要先預測，再用舊入口檢查回歸結果。

另外，`print(SampleSource)` 只負責固定標籤及轉交，能讓輸出規則集中管理。對 AI 的程式建議，也必須先判斷它是否符合明確的輸出契約，再決定要保留、修正或拒絕，而不是以程式能執行作為唯一標準。
