# 物件導向程式設計｜第十週實作報告

**課程日期：** 2026 年 12 月 11 日  
**主題：** 方法過載（Method Overloading）與樣本報表  
**程式目錄：** `java-10/src/`

## 一、實作目的

本週延續探測車任務系統，練習在既有的 `SampleReport` 中加入不同參數的 `print()` 方法，讓同一個報表工具能依需求輸出「一般樣本摘要」、「探測車詳報」與「手動清點」三種格式。除完成課堂 TODO 1～4，也實作課後的單參數快速查詢，並確認新增方法後不影響原有任務和報表。

本次實作的關鍵在於：**方法過載依呼叫時的參數個數與宣告型態，在編譯時決定要使用哪個方法。** 即使兩個變數指向同一台 `HeavyRover`，以 `Rover` 或 `SampleSource` 參考呼叫，也可能得到不同的報表格式。

## 二、程式設計與 TODO 完成內容

| 項目 | 修改位置 | 實作內容 |
| --- | --- | --- |
| TODO 1 | `src/SampleReport.java` | 新增 `print(String label, Rover rover)`，印出樣本數及能源。 |
| TODO 2 | `src/SampleReportDemo.java` | 使用 `SampleSource` 參考呼叫原本的共用報表，使舊入口維持只顯示樣本數的格式。 |
| TODO 3 | `src/SampleReport.java` | 新增 `print(String label, int samples)`；共用版本透過此方法集中處理輸出格式。 |
| TODO 4 | `src/SampleOverloadDemo.java` | 使用同一台重型車、樣本盒、空盒與整數，依指定順序示範六種呼叫。 |
| 課後練習 | `src/SampleReport.java`、`QuickQueryDemo.java` | 新增 `print(SampleSource source)`；固定使用「快速查詢」標籤，並測試有樣本與零樣本兩種情況。 |

最終的 `SampleReport` 提供四個方法簽名：

```java
print(String label, SampleSource source)
print(String label, Rover rover)
print(String label, int samples)
print(SampleSource source)
```

共用版透過 `source.getSamples()` 取得數量，再轉交 `print(String, int)`。車輛詳報則額外讀取 `rover.getEnergy()`。單參數快速查詢只補上固定標籤，並沿用共用版，不重複撰寫格式字串。

## 三、課堂 TODO 1～4 驗收

### 3.1 舊入口的三階段比較

依教材先記錄預期，再比較新增過載前後的行為：

| 階段 | 重型車第一行結果 | 說明 |
| --- | --- | --- |
| 僅有共用 `SampleSource` 版本 | `重型探測車 樣本數=6` | 尚無車輛詳報簽名，選用共用版。 |
| 新增 `Rover` 過載，原呼叫不變 | `重型探測車 樣本數=6 能源=8` | 因引數宣告為 `Rover`，改選較具體的詳報版。 |
| TODO 2 改用 `SampleSource` 參考 | `重型探測車 樣本數=6` | 明確選回共用版，恢復舊報表契約。 |

最終 `SampleReportDemo` 輸出：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

### 3.2 六種過載呼叫

`SampleOverloadDemo` 的預期與實際輸出一致：

```text
重型探測車 樣本數=6 能源=8
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
手動清點 樣本數=7
手動清點 樣本數=0
```

其中第一、二行使用**同一個重型探測車物件**。第一行透過 `Rover` 參考選到詳報；第二行透過 `SampleSource` 參考選到共用摘要。空盒與手動清點雖然都是 0，前者從 `SampleSource` 讀取，後者直接傳入 `int`，仍可分別驗證兩種方法簽名。

### 3.3 自訂邊界反例

為避免程式將樣本盒數量寫死為 4，在獨立測試副本把 `new SampleTray(4)` 暫改成 `new SampleTray(9)`，預測輸出第三行應為 `樣本盒 樣本數=9`。實際執行結果符合預測，其他五行保持正確；正式交件的示範程式仍使用原定的 4 份樣本。

## 四、課後練習：單參數快速查詢

新增的 `print(SampleSource source)` 將標籤固定為「快速查詢」，並呼叫共用摘要方法。`QuickQueryDemo` 針對任務後的重型車與空盒各呼叫一次。

| 測試 | 預期輸出 | 實際輸出 | 結果 |
| --- | --- | --- | --- |
| 任務後重型車 | `快速查詢 樣本數=6` | `快速查詢 樣本數=6` | PASS |
| 空樣本盒 | `快速查詢 樣本數=0` | `快速查詢 樣本數=0` | PASS |

**思考題：為什麼用 `Rover` 參考呼叫單參數版，卻只印出樣本數？**

因為這次呼叫只有一個參數，會選到唯一符合的 `print(SampleSource)`。進入該方法後，`source` 的宣告型態是 `SampleSource`，接著轉交 `print("快速查詢", source)` 時，仍然會選用共用摘要版本，因此不會輸出能源。這與 `HeavyRover` 覆寫 `exploreYield()` 的執行時多型不同。

## 五、AI 模擬錯誤審查與修正

教師提供的模擬 AI 程式在 `print(String, SampleSource)` 中加入 `instanceof Rover` 判斷，並將物件轉型後交給 `print(String, Rover)`。程式可編譯，但**違反共用報表只顯示樣本數的規格**。

在獨立測試副本執行相同的 `SampleOverloadDemo`，發現第二行出現以下差異：

| | 輸出 |
| --- | --- |
| 規格預期 | `重型探測車 樣本數=6` |
| 錯誤版本 | `重型探測車 樣本數=6 能源=8` |
| 最小修正後 | `重型探測車 樣本數=6` |

錯誤位置不在呼叫端，而是在共用方法內部額外轉交到車輛詳報。修正時只移除多餘的型別判斷與轉型呼叫，保留：

```java
public static void print(String label, SampleSource source) {
    print(label, source.getSamples());
}
```

使用相同案例重測後，六行均恢復預期格式；舊入口 `SampleReportDemo` 亦保持三行摘要。這個案例說明：**AI 給的程式即使能編譯，也仍須依照需求和測試輸出判斷是否可採納**。

## 六、回歸測試總表

| 驗收入口 | 主要檢查 | 結果 |
| --- | --- | --- |
| `SampleReportDemo` | 原本共用報表三行：6、4、0 | PASS |
| `SampleOverloadDemo` | 六種過載呼叫的格式與數值 | PASS |
| `QuickQueryDemo` | 單參數快速查詢：6、0 | PASS |
| `CompareMissions` | 一般車 `6/5/3`；重型車 `8/6/2`，兩者任務成功 | PASS |
| `HeavyRoverTry` | 15 個條件均顯示「相符」 | PASS（15/15） |
| `MissionLog` | 原有任務正常執行、一般車最終 `6/5/3` | PASS |
| 自訂邊界反例 | 樣本盒數量 4 改為 9 後正確反映 | PASS |
| 模擬 AI 錯誤修正 | 重現違規輸出、最小修正、同案例重測 | PASS |

**驗證環境：** `SampleOverloadDemo` 與 `QuickQueryDemo` 已於 IntelliJ IDEA（JDK 22）實際執行，分別輸出六行與兩行，並正常結束；其餘回歸、反例及模擬錯誤比較由 AI 協作環境使用 OpenJDK 21 另行編譯、執行並核對輸出。兩種環境的已重複驗證項目結果一致。

## 七、實作心得與結論

這次最容易混淆的是：Java 不會單純依照物件實際是哪一種車，就重新挑選同名 `print()` 方法。過載要先看引數的**宣告型態**；而方法覆寫才會依執行時的物件類別決定實際實作。新增一個方法簽名，甚至會改變原本舊程式選到的版本，所以修改後一定要做回歸檢查。

本週完成課堂 TODO 1～4、課後單參數快速查詢，以及模擬 AI 錯誤分析與相關驗收。最終交件保留 `src`、`LAB_REPORT.md` 與 `../AI_USAGE.md`，讓實作結果、規格判斷及 AI 協作過程可以相互對照。
