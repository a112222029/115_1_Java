// 課後必做入口：Rover 參考和樣本盒各呼叫一次單參數報表。
public class QuickQueryDemo {
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[]{1, 1, 2});
        SampleReport.print(rover);

        SampleSource emptyTray = new SampleTray(0);
        SampleReport.print(emptyTray);
    }
}
