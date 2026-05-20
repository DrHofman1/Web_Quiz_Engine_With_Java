package engine.service;

import engine.dto.Account;
import engine.repository.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository account,  PasswordEncoder passwordEncoder) {
        this.accountRepository = account;
        this.passwordEncoder = passwordEncoder;
    }

    public Account createAccount(Account account) {
        System.out.println("EMAIL: " + account.getEmail());
        System.out.println("EXISTS: " + accountRepository.existsById(account.getEmail()));


        if(this.accountRepository.existsById(account.getEmail())){
            return null;
        }
        account.setPassword(passwordEncoder.encode(account.getPassword()));
        return this.accountRepository.save(account);
    }


}
