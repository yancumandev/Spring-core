package dev.cuman.comands.processors;

import dev.cuman.account.AccountService;
import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountTransfer implements ProcessorsCommand {

    private final Scanner in;
    private final AccountService accountService;

    public AccountTransfer(Scanner in, AccountService accountService) {
        this.in = in;
        this.accountService = accountService;
    }


    @Override
    public void processCommand() {
        System.out.println("Enter source account ID:");
        Long idAccount = Long.valueOf(in.nextLine());
        System.out.println("Enter target account ID:");
        Long targetIdAccount = Long.valueOf(in.nextLine());
        System.out.println("Enter amount to transfer:");
        Double amountTransfer = Double.valueOf(in.nextLine());
        accountService.transfer(idAccount, targetIdAccount, amountTransfer);
        System.out.printf("Amount %.2f transferred from account ID %d to account ID %d.%n", amountTransfer, idAccount, targetIdAccount);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.ACCOUNT_TRANSFER;
    }
}
