package ra.edu.ptit_cntt2_it210_dgnl.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long id;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên từ 5 đến 100 ký tự")
    @Pattern(regexp = "^[^0-9]*$", message = "Họ tên không được chứa số")
    @Column(name = "full_name")
    private String fullName;

    @NotBlank(message = "Chức vụ không được để trống")
    private String position;

    @NotNull(message = "Lương không được để trống")
    @Min(value = 3, message = "Lương thấp nhất là 3.0 triệu")
    @Max(value = 100, message = "Lương cao nhất là 100.0 triệu")
    private Double salary;

    @NotNull(message = "Ngày vào làm không được để trống")
    @Past(message = "Ngày vào làm phải nhỏ hơn ngày hiện tại")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "hire_date")
    private LocalDate hireDate;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    @Column(unique = true)
    private String email;
}
