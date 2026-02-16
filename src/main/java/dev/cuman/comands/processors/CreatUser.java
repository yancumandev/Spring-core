package dev.cuman.comands.processors;

import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import dev.cuman.user.User;
import dev.cuman.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class CreatUser implements ProcessorsCommand {

    private final Scanner in;
    private final UserService userService;

    public CreatUser(Scanner in, UserService userService) {
        this.in = in;
        this.userService = userService;
    }

    @Override
    public void processCommand() {
        System.out.println("Enter login for new user:");
        String login = in.nextLine();
        User user = userService.create(login);
        System.out.println("User created: " + user);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.USER_CREATE;
    }

}
