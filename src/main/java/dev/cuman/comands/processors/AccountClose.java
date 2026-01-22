package dev.cuman.comands.processors;

import dev.cuman.account.Account;
import dev.cuman.account.AccountService;
import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import dev.cuman.user.User;
import dev.cuman.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountClose implements ProcessorsCommand {

    private final Scanner in;
    private final AccountService accountService;
    private final UserService userService;

    public AccountClose(Scanner in, AccountService accountService, UserService userService) {
        this.in = in;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void processCommand() {
        System.out.println("Enter account ID to close: ");
        Long idAccount = Long.valueOf(in.nextLine());
        Account account = accountService.closeAccount(idAccount);

        User user = userService.findUserById(account.getUserId()).orElseThrow(() ->
                new IllegalArgumentException(" обработка ошибки в самом обработчике команд %s".formatted(account.getUserId())));
        user.getAccountList().remove(account);

        System.out.printf("Account with ID %s has been closed.  %n", idAccount);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.ACCOUNT_CLOSE;
    }
}
