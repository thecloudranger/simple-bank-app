package com.example.banking.service;

import com.example.banking.model.Account;
import com.example.banking.model.Customer;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountManagementService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final Random random = new Random();

    private static final String TYPE_SAVINGS = "SAVINGS";
    private static final BigDecimal MIN_SAVINGS_DEPOSIT = new BigDecimal("100.00");

    @Transactional
    public Account createAccount(Long customerId, String accountType, BigDecimal initialDeposit) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));

        validateInitialDeposit(accountType, initialDeposit);

        Account account = new Account();
        account.setCustomer(customer);
        account.setAccountNumber(generateUniqueAccountNumber());
        account.setAccountType(Account.AccountType.valueOf(accountType.toUpperCase()));
        account.setBalance(initialDeposit);
        account.setStatus(Account.AccountStatus.ACTIVE);

        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public List<Account> getCustomerAccounts(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new RuntimeException("Customer not found with ID: " + customerId);
        }
        return accountRepository.findByCustomerId(customerId);
    }

    @Transactional
    public void closeAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + accountId));

        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalStateException("Account cannot be closed. Balance must be zero. Current balance: " + account.getBalance());
        }

        account.setStatus(Account.AccountStatus.CLOSED);
        accountRepository.save(account);
    }

    private void validateInitialDeposit(String accountType, BigDecimal deposit) {
        if (deposit == null || deposit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative");
        }

        if (TYPE_SAVINGS.equalsIgnoreCase(accountType) && deposit.compareTo(MIN_SAVINGS_DEPOSIT) < 0) {
            throw new IllegalArgumentException("Minimum deposit for a savings account is $" + MIN_SAVINGS_DEPOSIT);
        }
    }

    private String generateUniqueAccountNumber() {
        String accountNumber;
        boolean exists;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                sb.append(random.nextInt(10));
            }
            accountNumber = sb.toString();
            exists = accountRepository.existsByAccountNumber(accountNumber);
        } while (exists);
        
        return accountNumber;
    }
}