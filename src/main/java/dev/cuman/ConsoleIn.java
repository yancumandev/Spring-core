package dev.cuman;

import dev.cuman.comands.ConsoleCommandType;
import dev.cuman.comands.ProcessorsCommand;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Scanner;

@Component
public class ConsoleIn {

    private final Scanner in;
    private final Map<ConsoleCommandType, ProcessorsCommand> commandMap;

    public ConsoleIn(Map<ConsoleCommandType, ProcessorsCommand> commandMap) {
        this.commandMap = commandMap;
        this.in = new Scanner(System.in);
    }

    public void startApp() {
        System.out.println("СТАРТ App ");
        while (!Thread.currentThread().isInterrupted()) {
            ConsoleCommandType commandsType = listenNextOperation();
            if (commandsType == null) {
                return;
            }
            consoleIn(commandsType);
            System.out.println();
        }
    }

    private ConsoleCommandType listenNextOperation() {
        System.out.println("Please enter one of operation type:");
        printAllCommands();
        while (!Thread.currentThread().isInterrupted()) {
            String nextOperation = in.nextLine();
            try {
                return ConsoleCommandType.valueOf(nextOperation);
            } catch (IllegalArgumentException e) {
                System.out.printf("Нет такой команды: %s  %n", nextOperation);
            }
        }
        return null;
    }

    private void consoleIn(ConsoleCommandType consoleCommandType) {
        try {
            ProcessorsCommand processor = commandMap.get(consoleCommandType);
            processor.processCommand();
        } catch (Exception e) {
            System.out.printf("Попытка ввода: %s + Ошибка %s  \n", e.getMessage(), consoleCommandType);
        }
    }

    private void printAllCommands() {
        commandMap.keySet().forEach(System.out::println);
    }


    public void endApp() {
        System.out.println("App завершено ");
    }
}




