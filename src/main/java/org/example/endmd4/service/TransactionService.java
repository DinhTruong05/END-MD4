package org.example.endmd4.service;

import org.example.endmd4.model.Transaction;
import org.example.endmd4.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public Optional<Transaction> getById(String maGd) {
        return repo.findById(maGd);
    }

    public void save(Transaction gd) {
        repo.save(gd);
    }

    public void delete(String maGd) {
        repo.deleteById(maGd);
    }

    public List<Transaction> search(String ten, String loai) {
        String keyword = (ten == null || ten.isEmpty()) ? "" : ten.trim();
        if (loai == null || loai.isEmpty()) {
            return repo.findByKhachHangTenContainingIgnoreCase(keyword);
        }
        return repo.findByKhachHangTenContainingIgnoreCaseAndLoaiDichVu(keyword, loai.trim());
    }


}
