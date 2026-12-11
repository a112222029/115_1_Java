// 第十週：六行輸出，對照同一物件經不同宣告型態選用哪個 print。
public class SampleOverloadDemo {
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        // TODO 4：依教材 C 段順序比較六種呼叫。
        SampleSource source = rover;
        SampleReport.print("重型探測車", rover);
        SampleReport.print("重型探測車", source);
        SampleReport.print("樣本盒", new SampleTray(4));
        SampleReport.print("空盒", new SampleTray(0));
        SampleReport.print("手動清點", 7);
        SampleReport.print("手動清點", 0);
    }
}
