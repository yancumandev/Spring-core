package dev.cuman.comands;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Configuration
public class ConfigCommands {

    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }

    @Bean
    public Map<ConsoleCommandType, ProcessorsCommand> commandMap(List<ProcessorsCommand> commandList) {
        Map<ConsoleCommandType, ProcessorsCommand> map =
                commandList
                        .stream()
                        .collect(
                                Collectors.toMap(
                                        ProcessorsCommand::getCommandType,
                                        processorsCommand -> processorsCommand
                                )
                        );
        return map;
    }

}
