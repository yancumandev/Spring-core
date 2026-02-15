package dev.cuman.account;

import dev.cuman.user.User;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class AccountService {

    private Long IdAccount;
    private final Map<Long, Account> accountMap;
    private final AccountProperties accountProperties;

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
        this.IdAccount = 1L;
        this.accountMap = new HashMap<>();
    }

    public Account createAccount(User newUser) {
        Long newAccount = IdAccount++;
        Account account = new Account(newAccount, newUser.getId(), (double) accountProperties.getDefaultAccountAmount());
        accountMap.put(newAccount, account);
        return account;
    }

    public Optional<Account> findByAccountId(Long id) {
        return Optional.ofNullable(accountMap.get(id));
    }

    public List<Account> getAllUserAccounts(Long userId) {
        return accountMap.values()
                .stream()
                .filter(account -> account.getUserId() == userId)
                .toList();
    }

    public void addDeposit(Long accountId, Double moneyToDeposit) {
        Account accountToDeposit = findByAccountId(accountId)
                .orElseThrow(() -> new IllegalArgumentException("не найден аккаунт с ID %s".formatted(accountId)));
        if (moneyToDeposit <= 0) {
            throw new IllegalArgumentException("Нельзя внести отрицательное значение %s".formatted(moneyToDeposit));
        }
        accountToDeposit.setMoneyAmount(accountToDeposit.getMoneyAmount() + moneyToDeposit);
    }

    public Account closeAccount(Long idAccount) {
        var accountToDrop = findByAccountId(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("такого аккаунта c ID: %s нет".formatted(idAccount)));
        List<Account> accountList = getAllUserAccounts(accountToDrop.getUserId());
        if (accountList.size() == 1) {
            throw new IllegalArgumentException("не можешь закрыть аккаунт так как он один !");
        }
        Account accountToDeposit = accountList.stream()
                .filter(it -> it.getId() != idAccount)
                .findFirst()
                .orElseThrow();

        accountToDeposit.setMoneyAmount(accountToDeposit.getMoneyAmount() + accountToDrop.getMoneyAmount());
        accountMap.remove(idAccount);
        return accountToDrop;
    }

    public void withdrawFromAccount(Long idAccount, Double amountWithdraw) {
        var account = findByAccountId(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("такого аккаунта нет с ID %d ".formatted(idAccount)));
        if (amountWithdraw <= 0) {
            throw new IllegalArgumentException("нельзя списать отрицательное значение");
        }
        if (account.getMoneyAmount() < amountWithdraw) {
            throw new IllegalArgumentException("недостаточно средств на аккаунте");
        }
        account.setMoneyAmount(account.getMoneyAmount() - amountWithdraw);
    }

    public void transfer(Long idAccount, Long targetIdAccount, Double amountTransfer) {
        if (amountTransfer < 10) {
            throw new IllegalArgumentException(
                    "сумма перевода должна быть больше 10"
            );
        }
        var acc1 = findByAccountId(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("такого аккаунта с id = %d  НЕТ".formatted(idAccount)));
        var acc2 = findByAccountId(targetIdAccount)
                .orElseThrow(() -> new IllegalArgumentException("такого аккаунта с id = %d  НЕТ".formatted(targetIdAccount)));
        if (acc1.getMoneyAmount() < amountTransfer) {
            throw new IllegalArgumentException(
                    "недостаточно средств  Ваш баланс %.2f".formatted(acc1.getMoneyAmount()));
        }

        double totalAmountToDeposit;

        if (!acc1.getUserId().equals(acc2.getUserId())) {
            BigDecimal amount = BigDecimal.valueOf(amountTransfer);
            BigDecimal commissionRate = BigDecimal.valueOf(accountProperties.getTransferCommission());

            BigDecimal commission = amount.multiply(commissionRate);
            BigDecimal total = amount.subtract(commission)
                    .setScale(2, RoundingMode.HALF_UP); // обычно деньги до 2 знаков

            totalAmountToDeposit = total.doubleValue();
        } else {
            totalAmountToDeposit = amountTransfer;
        }

        acc1.setMoneyAmount(acc1.getMoneyAmount() - amountTransfer);
        acc2.setMoneyAmount(acc2.getMoneyAmount() + totalAmountToDeposit);
    }
}

