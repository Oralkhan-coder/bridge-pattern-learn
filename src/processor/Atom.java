package processor;

import processor.interfaces.IProcessor;

public class Atom implements IProcessor {

    @Override
    public String showType() {
        return "Intel Atom x7000C \n";
    }
}