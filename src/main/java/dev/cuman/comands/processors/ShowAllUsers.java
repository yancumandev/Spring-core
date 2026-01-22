package dev.cuman.comands.processors;

import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import dev.cuman.user.User;
import dev.cuman.user.UserService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShowAllUsers implements ProcessorsCommand {

    private final UserService userService;

    public ShowAllUsers(UserService userService) {
        this.userService = userService;
    }


    @Override
    public void processCommand() {
        List<User> users = userService.getAll();
        users.forEach(System.out::println);
    }

    @Override
    public ConsoleCommandType getCommandType() {
        return ConsoleCommandType.SHOW_ALL_USERS;
    }
}
