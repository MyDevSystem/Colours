package com.zakdevsystem.colours;

import com.zakdevsystem.colours.services.ColorPrinter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ColoursApplication implements CommandLineRunner {

	private final ColorPrinter colorPrinter;

	public ColoursApplication(ColorPrinter colorPrinter){
		this.colorPrinter = colorPrinter;
	}

	public static void main(String[] args) {
		SpringApplication.run(ColoursApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("*******************************************************");
		System.out.println("*******************************************************");
		System.out.println("\n");
		System.out.println(colorPrinter.print());
		System.out.println("\n");
		System.out.println("*******************************************************");
		System.out.println("*******************************************************");
	}
}
