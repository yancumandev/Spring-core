package dev.cuman.comands.processors;

import dev.cuman.account.AccountService;
import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import dev.cuman.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountDeposit implements ProcessorsCommand {

    private final Scanner in;
    private final AccountService accountService;

    public AccountDeposit(Scanner in, AccountService accountService) {
        this.in = in;
        this.accountService = accountService;
    }

    @Override
    public void processCommand() {
        System.out.println("Enter account ID:");
        Long idAccount = Long.valueOf(in.nextLine());
        accountService.findByAccountId(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("такого аккаунта с id = %s НЕТ".formatted(idAccount)));
        System.out.println("Enter amount to deposit:");
        Double amount = Double.valueOf(in.nextLine());
        accountService.addDeposit(idAccount, amount);
        System.out.printf("Amount %.2f deposited to account ID: %s %n ", amount, idAccount);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.ACCOUNT_DEPOSIT;
    }
}
