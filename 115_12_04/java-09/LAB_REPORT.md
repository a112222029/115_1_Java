# 物件導向程式設計｜第九週實作報告

**課程主題：** 抽象類別（Abstract Class）、介面（Interface）與共用樣本報表  
**作業目錄：** `115_12_04/java-09/src/`  
**依據教材：** 教師 `week09/starter`、第九週講義 A–G 與課後 `SampleBatch` 規格

## 一、實作目的

本週延續前一週火星探測車任務系統，將探測車共有的行動流程集中於抽象父類別 `Rover`，要求具體車種各自提供探索產量；另一方面，透過 `SampleSource` 介面，讓探測車與沒有繼承關係的樣本盒，都能交給同一個 `SampleReport` 顯示樣本數。

實作範圍包含課堂 TODO 1～4、課後兩批樣本整合練習、抽象類別的編譯限制、既有任務回歸檢查，以及教師模擬 AI 程式的參數設計審查。正式程式使用原本的主控台環境與既有 `Mission` 系列類別，不更換前週的任務規則。

## 二、程式設計與完成內容

| 項目 | 檔案 | 設計與功能 |
| --- | --- | --- |
| TODO 1 | `StandardRover.java` | 繼承 `Rover`，以 `@Override` 實作 `exploreYield()`，每次探索增加 2 份樣本。 |
| TODO 2 | `Rover.java` | 改為 `abstract class`，將 `exploreYield()` 宣告為抽象方法；共同的扣能源、探索、掃描與計次流程維持不變。 |
| TODO 3a | `SampleSource.java` | 宣告 `int getSamples()`，定義唯讀樣本數能力。 |
| TODO 3b | `Rover.java` | 宣告 `implements SampleSource`，以既有 `getSamples()` 履行介面契約。 |
| TODO 3c | `SampleTray.java` | 獨立實作 `SampleSource`，從自身欄位回傳樣本數，不繼承 `Rover`。 |
| TODO 4 | `SampleReport.java`、`SampleReportDemo.java` | 使用 `print(String, SampleSource)` 讀取重型車、樣本盒與空盒，依來源各印一行。 |
| 課後練習 | `SampleBatch.java`、`SampleBatchDemo.java` | 新增兩批樣本來源，透過同一個報表方法顯示合計、零樣本與重複讀取。 |

最終正式 `src/` 共 **14 支 Java 檔案**：教師提供的 12 支基礎檔案（完成需修改的 TODO）及新加入的 `SampleBatch`、`SampleBatchDemo`。既有的 `HeavyRover`、`Mission`、`MissionLog`、`MissionStep` 等類別沿用前週邏輯。

### 2.1 為什麼要改為抽象類別？

原本 `Rover` 對探索產量提供預設值 2，新的車種即使忘記覆寫也能編譯。改為 `protected abstract int exploreYield();` 後，每個具體探測車都必須說明自己的產量。一般車的 `StandardRover` 回傳 2、重型車 `HeavyRover` 回傳 3；父類別 `explore()` 仍統一負責扣 6 格能源、加樣本、計成功行動次數。

因此，抽象類別保留**共同狀態與行為流程**，抽象方法則將**車種差異**留給子類別。`Mission` 的欄位仍可宣告為 `Rover`，因為抽象類別不能直接建立物件，但仍可作為變數、欄位及參數型態，接收具體子類別物件。

### 2.2 為什麼使用介面？

樣本盒不是探測車：它沒有能源、不需要探索，也不應具有 `execute()` 行為。若讓 `SampleTray extends Rover`，會錯誤地繼承一整套與樣本盒無關的責任。

兩者真正共同的能力只有「提供樣本數」，因此使用 `SampleSource`：

```java
public interface SampleSource {
    int getSamples();
}
```

報表只依賴 `SampleSource`，不需要知道輸入物件是探測車還是樣本盒。讀取樣本數不修改來源狀態，符合老師要求的介面契約。

## 三、課堂程式與回歸測試

### 3.1 共用樣本報表

`SampleReportDemo` 先使重型探測車執行 `{1, 1, 2}`，再將它與含 4 份樣本、含 0 份樣本的兩個樣本盒交給同一個 `SampleReport.print`。預期和實際輸出一致：

```text
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

這三行驗證了兩件事：報表能接收兩種不具繼承關係的物件；每一行都讀取各自物件的資料，而不是硬寫固定數字。

### 3.2 第八週任務功能回歸

`CompareMissions` 使用同一份 `{1, 1, 2}` 指令腳本，兩台車結果如下：

| 比較項目 | 一般探測車 | 重型探測車 |
| --- | ---: | ---: |
| 每次探索增加樣本 | 2 | 3 |
| 讀取指令步數 | 3 | 2 |
| 略過的後續指令 | 0 | 1 |
| 最終能源 | 6 | 8 |
| 最終樣本 | 5 | 6 |
| 成功行動次數 | 3 | 2 |
| 任務結果 | 任務成功 | 任務成功 |

`MissionLog` 仍呈現一般車 `6/5/3` 的成功結果。`HeavyRoverTry` 的 15 項檢查全部顯示「相符」。這表示將 `Rover` 抽象化並加入介面後，原有探測車的行動規則未受影響。

### 3.3 抽象類別的編譯限制

在**獨立實驗副本**嘗試使用 `new Rover(20, 0)`，預測編譯器會拒絕直接建立抽象類別。實際編譯產生：

```text
error: Rover is abstract; cannot be instantiated
```

此實驗印證抽象類別能作為宣告型態，但不能直接 `new`；正式 `src` 並未保留這段錯誤程式。

## 四、課後作業：兩批樣本合計

`SampleBatch` 的建構子接收兩個介於 0～100 的樣本數，分別保存於 `private final` 欄位；`getSamples()` 回傳兩批合計。它實作 `SampleSource`，因此**不必修改原本的 `SampleReport.print(String, SampleSource)`**，就能套用同一種報表格式。

### 4.1 自訂驗收案例與漏算分析

本次自訂兩批數量為 **7 份與 11 份**，正確總數應為 **18 份**。這個案例與教師示範數字不同，而且能清楚辨識「漏算任一批」的錯誤：

| 計算方式 | 會印出的樣本數 | 判定 |
| --- | ---: | --- |
| 正確計入 7 + 11 | 18 | 正確 |
| 漏算第一批，只計 11 | 11 | 錯誤 |
| 漏算第二批，只計 7 | 7 | 錯誤 |

另外加入「兩批都是 0」的邊界案例，以及「同一物件重讀一次」的一致性案例。`SampleBatchDemo` 實際輸出：

```text
兩批合計 樣本數=18
空批次 樣本數=0
重讀確認 樣本數=18
```

三行皆與預期一致。讀取兩次都是 18，顯示 `getSamples()` 只計算、回傳數量，沒有更動樣本批次的內容。

### 4.2 額外反例：防止寫死來源數量

另在隔離測試入口建立 `new SampleTray(9)`，並傳入既有報表方法。實際輸出為：

```text
額外樣本盒 樣本數=9
```

結果隨來源資料變動，能排除報表只會印示範數字 4 的錯誤。此驗證不修改正式程式的三行示範。

## 五、教師模擬 AI 錯誤審查

教師提供的模擬 AI 版本將報表方法的第二個參數宣告為 `Rover`：

```java
public static void print(String label, Rover source)
```

這種寫法能讀取探測車的 `getSamples()`，卻無法處理樣本盒；由於 `SampleTray` 並不是 `Rover` 子類別，它無法通過編譯時型別檢查。將模擬版本放入獨立副本後，編譯器實際出現：

```text
error: incompatible types: SampleTray cannot be converted to Rover
```

**最小修正**是只將參數型態改為 `SampleSource`：

```java
public static void print(String label, SampleSource source) {
    System.out.println(label + " 樣本數=" + source.getSamples());
}
```

改正後重新編譯、執行 `SampleReportDemo`，恢復 **6、4、0** 三行；`SampleBatchDemo` 也能顯示 **18、0、18**。因此本次判斷是：採用模擬回覆的讀取與格式概念，**不採用將來源限制為 `Rover` 的參數設計**。

## 六、測試總表

| 測試入口或情境 | 驗收結果 | 判定 |
| --- | --- | --- |
| 14 支 Java 原始碼編譯 | 無錯誤 | PASS |
| `SampleReportDemo` | 重型車 6、樣本盒 4、空盒 0 | PASS |
| `SampleBatchDemo` | 7 + 11 = 18、零樣本 0、重讀仍 18 | PASS |
| `CompareMissions` | 一般車 `6/5/3`、重型車 `8/6/2` | PASS |
| `MissionLog` | 原任務結果不變 | PASS |
| `HeavyRoverTry` | 15 項全部「相符」 | PASS（15/15） |
| 抽象類別實驗 | 直接 `new Rover()` 如預期編譯失敗 | PASS（限制驗證） |
| 額外樣本盒反例 | `SampleTray(9)` 印 9 | PASS |
| 教師模擬 AI 錯誤 | `Rover` 參數不接受樣本盒；改為 `SampleSource` 後通過 | PASS（審查） |

**驗證環境與來源：** 本文件記載的編譯、回歸測試及隔離實驗，均由 AI 協作環境使用 OpenJDK 21 實際執行並核對輸出。執行環境與結果已如實標示，正式程式維持教師第九週的 Java 語法範圍。

## 七、心得與結論

本週最重要的差別，是抽象類別解決「同一類物件的共同狀態與行動流程」，介面則解決「不同類物件只需要共享一種能力」。把 `Rover` 改成抽象類別後，編譯器會要求新車種交代探索產量，避免默默使用預設值；把報表參數改成 `SampleSource`，則讓樣本盒、探測車與兩批樣本都能使用同一個方法。

透過原有任務回歸、兩批樣本驗收、抽象類別編譯限制及模擬 AI 錯誤審查，可以分別檢查**行為是否維持、資料是否正確、型別規則是否有效，以及 AI 建議是否真正符合需求**。正式程式沒有引入 GUI、資料庫或額外依賴，維持本週教材的設計範圍。
