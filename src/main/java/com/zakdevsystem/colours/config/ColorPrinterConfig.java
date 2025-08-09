package com.zakdevsystem.colours.config;

import com.zakdevsystem.colours.services.BluePrinter;
import com.zakdevsystem.colours.services.ColorPrinter;
import com.zakdevsystem.colours.services.GreenPrinter;
import com.zakdevsystem.colours.services.RedPrinter;
import com.zakdevsystem.colours.services.impl.ColorPrinterImpl;
import com.zakdevsystem.colours.services.impl.EnglishBluePrinter;
import com.zakdevsystem.colours.services.impl.EnglishGreenPrinter;
import com.zakdevsystem.colours.services.impl.EnglishRedPrinter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ColorPrinterConfig {

    @Bean
    public RedPrinter redPrinter(){
        return new EnglishRedPrinter();
    }

    @Bean
    public BluePrinter bluePrinter(){
        return new EnglishBluePrinter();
    }

    @Bean
    public GreenPrinter greenPrinter(){
        return new EnglishGreenPrinter();
    }

    @Bean
    public ColorPrinter colorPrinter(RedPrinter redPrinter, BluePrinter bluePrinter, GreenPrinter greenPrinter){
        return new ColorPrinterImpl(redPrinter, bluePrinter, greenPrinter);
    }
}
