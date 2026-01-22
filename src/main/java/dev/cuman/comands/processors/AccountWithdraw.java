package dev.cuman.comands.processors;

import dev.cuman.account.AccountService;
import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountWithdraw implements ProcessorsCommand {

    private final Scanner in;
    private final AccountService accountService;

    public AccountWithdraw(Scanner in, AccountService accountService) {
        this.in = in;
        this.accountService = accountService;
    }

    @Override
    public void processCommand() {
        System.out.println("Enter account ID to withdraw from:");
        Long idAccount = Long.valueOf(in.nextLine());
        System.out.println("Enter amount to withdraw:");
        Double amount = Double.valueOf(in.nextLine());
        accountService.withdrawFromAccount(idAccount, amount);
        System.out.printf("успешный вывод %s  с аккаунт ID %d", amount, idAccount);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.ACCOUNT_WITHDRAW;
    }
}
