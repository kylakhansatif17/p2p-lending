package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import com.p2p.service.LoanService;

public class LoanServiceTest {

    @Test
    public void shouldRejectLoanWhenBorrowerNotVerified() {

        Borrower borrower = new Borrower(false, 700);
        LoanService loanService = new LoanService();

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, BigDecimal.valueOf(1000));
        });
    }

    @Test
    public void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, BigDecimal.ZERO);
        });
    }

    @Test
    public void shouldApproveLoanWhenCreditScoreHigh() {
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();

        Loan loan = loanService.createLoan(borrower, BigDecimal.valueOf(1000));

        assertEquals(Loan.Status.APPROVED, loan.getStatus());
    }

    @Test
    public void shouldRejectLoanWhenCreditScoreLow() {
        Borrower borrower = new Borrower(true, 500);
        LoanService loanService = new LoanService();

        Loan loan = loanService.createLoan(borrower, BigDecimal.valueOf(1000));

        assertEquals(Loan.Status.REJECTED, loan.getStatus());
    }

}
