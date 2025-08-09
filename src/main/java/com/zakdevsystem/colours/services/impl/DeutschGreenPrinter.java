package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.GreenPrinter;
import org.springframework.stereotype.Component;

@Component
public class DeutschGreenPrinter implements GreenPrinter {
    @Override
    public String print() {
        return "Grun";
    }
}
