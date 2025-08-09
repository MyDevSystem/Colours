package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.BluePrinter;
import org.springframework.stereotype.Component;

@Component
public class EnglishBluePrinter implements BluePrinter {
    @Override
    public String print() {
        return "blue";
    }
}
