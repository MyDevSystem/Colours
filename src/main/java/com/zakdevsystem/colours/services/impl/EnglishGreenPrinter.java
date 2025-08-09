package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.GreenPrinter;
import org.springframework.stereotype.Component;


public class EnglishGreenPrinter implements GreenPrinter {

    @Override
    public String print() {
        return "green";
    }
}
