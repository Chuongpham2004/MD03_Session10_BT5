package org.example.md03_session10_bt5.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="patients")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên bệnh nhân không được để trống")
    @Column(nullable = false, length = 100)
    private String fullName;

    @Past(message = "Ngày sinh phải là một ngày trong quá khứ")
    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @NotBlank(message = "Giới tính không được để trống")
    @Column(nullable = false, length = 10)
    private String gender; // Có thể dùng Enum (MALE, FEMALE, OTHER) nếu muốn chặt chẽ hơn

    @NotBlank(message = "Số điện thoại không được để trống")
    @Column(unique = true, nullable = false, length = 15)
    private String phoneNumber;

    @Column(length = 255)
    private String address;
}
