package com.karthik.KarthikAssignment.logging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!dev")
public class DefaultMessageRunner implements CommandLineRunner {

    @Value("${app-default.message}")
    private String message;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(message);
    }
}
