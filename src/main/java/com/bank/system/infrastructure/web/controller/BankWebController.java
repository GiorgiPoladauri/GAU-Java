package com.bank.system.infrastructure.web.controller;

import com.bank.system.domain.model.Account;
import com.bank.system.usecase.port.inbound.BankUseCase;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
public class BankWebController {

    private final BankUseCase bankUseCase;

    public BankWebController(BankUseCase bankUseCase) {
        this.bankUseCase = bankUseCase;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {
        try {
            Account account = bankUseCase.login(username, password);
            session.setAttribute("userAccount", account.getAccountNumber());
            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String viewDashboard(HttpSession session, Model model) {
        String accountNumber = (String) session.getAttribute("userAccount");
        if (accountNumber == null) {
            return "redirect:/login";
        }
        try {
            Account account = bankUseCase.getAccountDetails(accountNumber);
            model.addAttribute("account", account);
            model.addAttribute("history", bankUseCase.getTransactionHistory(account.getId()));
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
        }
        return "dashboard";
    }

    @PostMapping("/dashboard/transfer")
    public String processTransfer(@RequestParam String sourceNumber,
                                  @RequestParam String destinationNumber,
                                  @RequestParam BigDecimal amount,
                                  @RequestParam String description,
                                  HttpSession session,
                                  Model model) { // 1. Added 'Model' here

        String loggedAccount = (String) session.getAttribute("userAccount");
        if (loggedAccount == null || !loggedAccount.equals(sourceNumber)) {
            return "redirect:/login";
        }

        try {
            bankUseCase.transferFunds(sourceNumber, destinationNumber, amount, description);
            return "redirect:/dashboard?success";
        } catch (Exception e) {
            // 2. Pass the error message to the page
            model.addAttribute("errorMessage", e.getMessage());

            // 3. Re-load the dashboard data so the page displays correctly
            Account account = bankUseCase.getAccountDetails(sourceNumber);
            model.addAttribute("account", account);
            model.addAttribute("history", bankUseCase.getTransactionHistory(account.getId()));

            return "dashboard"; // Stay on the dashboard view
        }
    }

    @GetMapping("/logout")
    public String handleLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}