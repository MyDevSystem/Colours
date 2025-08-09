package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.BluePrinter;
import org.springframework.stereotype.Component;

@Component
public class DeutschBluePrinter implements BluePrinter {
    @Override
    public String print() {
        return "Blau";
    }
}
