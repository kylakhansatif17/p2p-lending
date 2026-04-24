package com.p2p.service;

import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {
    private static final Logger logger = LogManager.getLogger(LoanService.class);

    public Loan createLoan(Borrower borrower, BigDecimal amount) {
        logger.info("Memulai pengajuan loan, amount: {}", amount);
        
        validateBorrower(borrower);
        validateAmount(amount);     

    Loan loan = new Loan();

        if (borrower.getCreditScore() >= 600) {
            loan.approve();
            // INFO: loan berhasil disetujui
            logger.info("Loan APPROVED - credit score: {} >= 600", borrower.getCreditScore());
        } else {
            loan.reject();
            // WARN: loan ditolak karena credit score rendah
            logger.warn("Loan REJECTED - credit score: {} < 600", borrower.getCreditScore());
        }
        return loan;
    }

    private void validateBorrower(Borrower borrower) {
        if (!borrower.canApplyLoan()) {
            // WARN: borrower belum KYC
            logger.warn("Borrower tidak terverifikasi - KYC gagal");
            throw new IllegalArgumentException("Borrower not verified");
        }
        // INFO: borrower lolos validasi
        logger.info("Borrower terverifikasi OK");
    }


   private void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            // ERROR: amount tidak valid, ini kesalahan input
            logger.error("Amount tidak valid: {} - harus lebih dari 0", amount);
            throw new IllegalArgumentException("Invalid amount");
        }
        // INFO: amount lolos validasi
        logger.info("Amount valid OK: {}", amount);
    }
}

