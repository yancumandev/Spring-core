package dev.cuman.user;

import dev.cuman.account.Account;
import dev.cuman.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class UserService {

    private Long loginId;
    private final Map<Long, User> mapUsers;
    private final Set<String> namesReserved;
    private final AccountService accountService;

    public UserService(AccountService accountService) {
        this.accountService = accountService;
        this.loginId = 1L;
        this.mapUsers = new HashMap<>();
        this.namesReserved = new HashSet<>();
    }

    public User create(String login_user) {
        if (namesReserved.contains(login_user)) {
            throw new IllegalArgumentException("Имя уже занято %s".formatted(login_user));
        }
        namesReserved.add(login_user);
        User newUser = new User(loginId++, login_user, new ArrayList<>());

        Account newAccount = accountService.createAccount(newUser);
        newUser.getAccountList().add(newAccount);
        mapUsers.put(newUser.getId(), newUser);
        return newUser;
    }

    public List<User> getAll() {
        return mapUsers.values().stream().toList();
    }

    public Optional<User> findUserById(Long id) {
        return Optional.ofNullable(mapUsers.get(id));
    }

    public void createAccountForUser(User user, Account account) {
        user.getAccountList().add(account);
    }
}
