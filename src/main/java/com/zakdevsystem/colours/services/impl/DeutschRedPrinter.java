package com.zakdevsystem.colours.services.impl;

import com.zakdevsystem.colours.services.RedPrinter;
import org.springframework.stereotype.Service;

@Service
public class DeutschRedPrinter implements RedPrinter {
    @Override
    public String print() {
        return "Rot";
    }
}