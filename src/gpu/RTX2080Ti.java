package gpu;

import gpu.abstracts.Computer;
import processor.interfaces.IProcessor;

public class RTX2080Ti extends Computer {
    public RTX2080Ti(IProcessor processor) {
        super(processor);
    }

    @Override
    public void showInfo() {
        System.out.println("Computer info: \nGPU: RTX2080Ti \nProcessor: " + this.processor.showType() );
    }
}
