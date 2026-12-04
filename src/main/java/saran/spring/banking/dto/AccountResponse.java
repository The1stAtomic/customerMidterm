package saran.spring.banking.dto;

import lombok.Builder;
import saran.spring.banking.entity.Account;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {

    public static AccountResponse toAccountEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
