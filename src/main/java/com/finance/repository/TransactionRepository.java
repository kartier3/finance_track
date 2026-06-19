package com.finance.repository;

import com.finance.model.Transaction;
import com.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser(User user);
    List<Transaction> findByUserAndType(User user, String type);
    List<Transaction> findByUserAndCreatedAtBetween(User user, LocalDateTime startDate, LocalDateTime endDate);
    List<Transaction> findByUserAndCategory(User user, String category);
}
