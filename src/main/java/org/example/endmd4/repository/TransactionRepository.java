package org.example.endmd4.repository;

import org.example.endmd4.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByKhachHangTenContainingIgnoreCaseAndLoaiDichVu(String ten, String loai);

    List<Transaction> findByKhachHangTenContainingIgnoreCase(String ten);
}