package processor;

import processor.interfaces.IProcessor;

public class Ryzen5 implements IProcessor {

    @Override
    public String showType() {
        return "AMD Ryzen 5 5600x \n";
    }
}
