package com.zakdevsystem.colours.config;

import com.zakdevsystem.colours.services.BluePrinter;
import com.zakdevsystem.colours.services.ColorPrinter;
import com.zakdevsystem.colours.services.GreenPrinter;
import com.zakdevsystem.colours.services.RedPrinter;
import com.zakdevsystem.colours.services.impl.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ColorPrinterConfig {

    @Bean
    public RedPrinter redPrinter(){
        return new DeutschRedPrinter();
    }

    @Bean
    public BluePrinter bluePrinter(){
        return new DeutschBluePrinter();
    }

    @Bean
    public GreenPrinter greenPrinter(){
        return new DeutschGreenPrinter();
    }

    @Bean
    public ColorPrinter colorPrinter(RedPrinter redPrinter, BluePrinter bluePrinter, GreenPrinter greenPrinter){
        return new ColorPrinterImpl(redPrinter, bluePrinter, greenPrinter);
    }
}
