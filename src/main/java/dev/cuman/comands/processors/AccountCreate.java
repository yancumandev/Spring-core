package dev.cuman.comands.processors;

import dev.cuman.account.AccountService;
import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import dev.cuman.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCreate implements ProcessorsCommand {


    private final Scanner in;
    private final UserService userService;
    private final AccountService accountService;

    public AccountCreate(Scanner in, UserService userService, AccountService accountService) {
        this.in = in;
        this.userService = userService;
        this.accountService = accountService;
    }

    @Override
    public void processCommand() {
        System.out.println("Enter the user id for which to create an account:");
        Long idUser = Long.valueOf(in.nextLine());
        var user = userService.findUserById(idUser).orElseThrow(() -> new IllegalArgumentException("такого пользователя c таким ID: %s  НЕТ"
                .formatted(idUser)));
        var account = accountService.createAccount(user);

        userService.createAccountForUser(user, account);
        System.out.printf("New account created with ID: %s for user: %s%n", account.getId(), user.getLogin());
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.ACCOUNT_CREATE;
    }
}
