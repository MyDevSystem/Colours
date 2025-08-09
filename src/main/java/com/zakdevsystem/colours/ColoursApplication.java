package com.zakdevsystem.colours;

import com.zakdevsystem.colours.services.ColorPrinter;
import com.zakdevsystem.colours.services.impl.ColorPrinterImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.java.Log;

@SpringBootApplication
public class ColoursApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ColoursApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		final ColorPrinter colorPrinter = new ColorPrinterImpl();
		System.out.println(colorPrinter.print());
	}
}
