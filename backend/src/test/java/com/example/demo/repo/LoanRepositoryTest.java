package com.example.demo.repo;


import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.demo.model.Loan;
import com.example.demo.model.LoanStatus;
import com.example.demo.repository.LoanRepository;

@DataMongoTest
class LoanRepositoryTest {

    @Autowired
    private LoanRepository loanRepository;

    @BeforeEach
    void setup() {
        loanRepository.deleteAll();

        Loan activeLoan = Loan.builder()
                .id("loan1")
                .clientName("Active Loan")
                .status(LoanStatus.DRAFT)
                .deleted(false)
                .build();

        Loan deletedLoan = Loan.builder()
                .id("loan2")
                .clientName("Deleted Loan")
                .status(LoanStatus.DRAFT)
                .deleted(true)
                .build();

        loanRepository.saveAll(List.of(activeLoan, deletedLoan));
    }

    /* ---------------- FIND ALL NON-DELETED ---------------- */

    @Test
    void findByDeletedFalse_returnsOnlyActiveLoans() {
        List<Loan> loans = loanRepository.findByDeletedFalse();

        assertEquals(1, loans.size());
        assertEquals("Active Loan", loans.get(0).getClientName());
        assertFalse(loans.get(0).isDeleted());
    }

    /* ---------------- PAGINATED FIND ---------------- */

    @Test
    void findByDeletedFalse_withPagination() {
        Page<Loan> page = loanRepository.findByDeletedFalse(PageRequest.of(0, 5));

        assertEquals(1, page.getTotalElements());
        assertEquals(1, page.getContent().size());
        assertEquals("Active Loan", page.getContent().get(0).getClientName());
    }

    /* ---------------- EMPTY RESULT ---------------- */

    @Test
    void findByDeletedFalse_returnsEmpty_whenAllDeleted() {
        loanRepository.deleteAll();

        Loan deletedLoan = Loan.builder()
                .id("loan3")
                .deleted(true)
                .build();

        loanRepository.save(deletedLoan);

        List<Loan> loans = loanRepository.findByDeletedFalse();

        assertTrue(loans.isEmpty());
    }
}

