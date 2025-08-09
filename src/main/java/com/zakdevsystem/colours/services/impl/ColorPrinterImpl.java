package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.BluePrinter;
import com.zakdevsystem.colours.services.ColorPrinter;
import com.zakdevsystem.colours.services.GreenPrinter;
import com.zakdevsystem.colours.services.RedPrinter;

public class ColorPrinterImpl implements ColorPrinter {

    private RedPrinter redPrinter;
    private BluePrinter bluePrinter;
    private GreenPrinter greenPrinter;

    public ColorPrinterImpl() {
        this.redPrinter = new EnglishRedPrinter();
        this.bluePrinter = new EnglishBluePrinter();
        this.greenPrinter = new EnglishGreenPrinter();
    }

    @Override
    public String print() {
        return String.join(", ", redPrinter.print(), bluePrinter.print(), greenPrinter.print());
    }
}
