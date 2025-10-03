package gpu.abstracts;

import processor.interfaces.IProcessor;

public abstract class Computer {
    protected IProcessor processor;

    public Computer(IProcessor processor) {
        this.processor = processor;
    }

    public abstract void showInfo();
}
