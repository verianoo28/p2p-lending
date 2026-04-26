package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.*;
import com.p2p.service.*;

public class LoanServiceTest {

    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = false)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);
        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();
        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act & Assert
        // =========================
        // Borrower mencoba mengajukan loan
        // sistem harus MENOLAK dengan melempar exception
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }
    // TC-02
    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        // =====================================================
        // SCENARIO:
        // Borrower valid (KYC = true)
        // Amount = 0 (tidak valid)
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(0);

        // =========================
        // Act & Assert
        // =========================
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }
    // TC-03
    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        // =====================================================
        // SCENARIO:
        // Borrower verified (KYC = true)
        // Credit score tinggi (>= 600)
        // Maka sistem harus APPROVE loan
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act
        // =========================
        Loan loan = loanService.createLoan(borrower, amount);

        // =========================
        // Assert
        // =========================
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
    }
    // TC-04
    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        // =====================================================
        // SCENARIO:
        // Borrower verified (KYC = true)
        // Credit score rendah (< 600)
        // Maka sistem harus REJECT loan
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        Borrower borrower = new Borrower(true, 500);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act
        // =========================
        Loan loan = loanService.createLoan(borrower, amount);

        // =========================
        // Assert
        // =========================
        assertEquals(Loan.Status.REJECTED, loan.getStatus());
    }
}