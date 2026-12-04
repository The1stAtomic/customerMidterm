package saran.spring.banking.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import saran.spring.banking.dto.AccountRequest;
import saran.spring.banking.dto.AccountResponse;
import saran.spring.banking.entity.Account;
import saran.spring.banking.repository.AccountRepository;

import java.util.List;
import java.util.Optional;

@Service
//@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest accountRequest) {
        Account account = new Account();
        account.setAccountName(accountRequest.accountName());
        account.setBalance(accountRequest.balance());

        return AccountResponse.toAccountEntity(accountRepository.save(account));
    }

    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::toAccountEntity)
                .toList();
    }

    public AccountResponse getAccountById(Integer id) {
        return AccountResponse.toAccountEntity(findAccountOrThrow(id));
    }

    public AccountResponse updatedAccount(Integer id, AccountRequest accountRequest) {
        Account exitedAaccount =findAccountOrThrow(id);
        exitedAaccount.setAccountName(accountRequest.accountName());
        exitedAaccount.setBalance(accountRequest.balance());

        return AccountResponse.toAccountEntity(accountRepository.save(exitedAaccount));
    }

    public String deletedAccount(Integer id) {
        Account exitedAccount = findAccountOrThrow(id);

        accountRepository.delete(exitedAccount);
        return "Deleted success";
    }


    private Account findAccountOrThrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }


}



