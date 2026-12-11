
public class CargoRover extends Rover {

    // 貨物數量，最多 3 件
    private int cargo;

    // 建構子：沿用父類別的能源與樣本
    public CargoRover(int energy, int samples) {
        super(energy, samples);
        cargo = 0;
    }

    // 取得目前貨物數量
    public int getCargo() {
        return cargo;
    }

    // 裝載貨物
    public String load(int amount) {

        // 任務停止後不能繼續裝貨
        if (isStopped()) {
            return "任務已停止";
        }

        // 數量不合理或超過容量
        if (amount <= 0 || amount > 3 - cargo) {
            return "已拒絕";
        }

        // 成功裝貨
        cargo += amount;
        return "成功";
    }
}
