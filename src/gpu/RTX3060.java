package gpu;

import gpu.abstracts.Computer;
import processor.interfaces.IProcessor;

public class RTX3060 extends Computer {
    public RTX3060(IProcessor processor) {
        super(processor);
    }

    @Override
    public void showInfo() {
        System.out.println("Computer info: \nGPU: RTX3060 \nProcessor: " + this.processor.showType() );
    }
}
