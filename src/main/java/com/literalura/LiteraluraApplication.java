package com.literalura;

import com.literalura.view.MenuConsola;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    private final MenuConsola menuConsola;

    public LiteraluraApplication(MenuConsola menuConsola) {
        this.menuConsola = menuConsola;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        menuConsola.mostrarMenu();
    }
}

