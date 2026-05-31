package com.bank.system;

import com.bank.system.infrastructure.database.entity.AccountDbEntity;
import com.bank.system.infrastructure.database.jpa.AccountJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;

import java.math.BigDecimal;

@SpringBootApplication
public class BankSystemApplication {

    public static void main(String[] args) {
        // Disables headless mode so Java is allowed to interact with your Mac's UI/Browser layer
        System.setProperty("java.awt.headless", "false");
        SpringApplication.run(BankSystemApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedDatabase(AccountJpaRepository repo) {
        return args -> {
            repo.deleteAll();

            AccountDbEntity acc1 = new AccountDbEntity();
            acc1.setAccountNumber("GE77TB1234567890");
            acc1.setUsername("user1");
            acc1.setPassword("pass1");
            acc1.setBalance(new BigDecimal("2500.00"));
            acc1.setAccountType("CHECKING");
            repo.save(acc1);

            AccountDbEntity acc2 = new AccountDbEntity();
            acc2.setAccountNumber("GE22TB0987654321");
            acc2.setUsername("user2");
            acc2.setPassword("pass2");
            acc2.setBalance(new BigDecimal("120.50"));
            acc2.setAccountType("SAVINGS");
            repo.save(acc2);
        };
    }

    /**
     * This listener waits until the backend engine is completely active,
     * checks your host operating system, and automatically opens the login page.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void autoOpenBrowser() {
        String url = "http://localhost:8080/login";
        String os = System.getProperty("os.name").toLowerCase();
        Runtime rt = Runtime.getRuntime();

        try {
            if (os.contains("mac")) {
                // Commands your Mac to open the default system browser
                rt.exec(new String[]{"open", url});
            } else if (os.contains("win")) {
                // Command syntax for Windows machines
                rt.exec(new String[]{"cmd", "/c", "start", url});
            } else if (os.contains("nix") || os.contains("nux")) {
                // Command syntax for Linux systems
                rt.exec(new String[]{"xdg-open", url});
            }
        } catch (Exception e) {
            System.err.println("ბრაუზერის ავტომატური გახსნა ვერ მოხერხდა: " + e.getMessage());
        }
    }
}