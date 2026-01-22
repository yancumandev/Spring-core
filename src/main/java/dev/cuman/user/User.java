package dev.cuman.user;

import dev.cuman.account.Account;

import java.util.List;

public class User {

    private final Long id;
    private final String login;
    private final List<Account> accountList;  // почему файнал ?  он же расширяемый будет ладно айди и имя финальное а лист то почему мы даже не указали что это аарай лист
    // но нам же нужен будет установить сет новое лист  или это идет через создание ерез класс

    public User(Long id, String login, List<Account> accountList) {
        this.id = id;
        this.login = login;
        this.accountList = accountList;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                '}';
    }
}
