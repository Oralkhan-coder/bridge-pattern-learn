import gpu.RTX2080Ti;
import gpu.RTX3060;
import gpu.abstracts.Computer;
import processor.CoreI5;
import processor.CoreI7;
import processor.Ryzen5;

public class Main {
    public static void main(String[] args) {
        Computer computer = new RTX3060(new CoreI7());
        computer.showInfo();

        Computer computer2 = new RTX2080Ti(new CoreI5());
        computer2.showInfo();

        Computer computer3 = new RTX3060(new Ryzen5());
        computer3.showInfo();
    }
}