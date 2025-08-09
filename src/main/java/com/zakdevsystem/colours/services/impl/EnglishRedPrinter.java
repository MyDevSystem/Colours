package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.RedPrinter;
import org.springframework.stereotype.Component;

@Component
public class EnglishRedPrinter implements RedPrinter {

    @Override
    public String print() {
        return "red";
    }
}
