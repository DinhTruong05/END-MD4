package org.example.endmd4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "giao_dich")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(regexp = "MGD-\\d{4}", message = "Mã giao dịch phải có định dạng MGD-XXXX, XXXX là 4 chữ số")
    private String maGiaoDich;

    @ManyToOne
    @JoinColumn(name = "khach_hang_id")
    private Customer khachHang;

    private String loaiDichVu;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "Ngày giao dịch không được để trống")
    @Future(message = "Ngày giao dịch phải lớn hơn ngày hiện tại")
    private LocalDate ngayGiaoDich;

    @NotNull(message = "Đơn giá không được để trống")
    @Min(value = 500000, message = "Đơn giá phải lớn hơn 500.000 VND")
    private Double donGia;
    private Double dienTich;
}
