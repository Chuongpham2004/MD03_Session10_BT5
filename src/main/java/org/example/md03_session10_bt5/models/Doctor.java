package org.example.md03_session10_bt5.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name="doctors")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên bác sĩ không được để trống")
    @Size(max = 100, message = "Tên bác sĩ không được vượt quá 100 ký tự")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Chuyên khoa không được để trống")
    @Column(nullable = false, length = 100)
    private String specialty; // Chuyên khoa (Ví dụ: Tim mạch, Thần kinh...)

    @NotBlank(message = "Số điện thoại không được để trống")
    @Column(unique = true, nullable = false, length = 15)
    private String phoneNumber;
}
