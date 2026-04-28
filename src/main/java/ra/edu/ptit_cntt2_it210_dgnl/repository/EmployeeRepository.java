package ra.edu.ptit_cntt2_it210_dgnl.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ptit_cntt2_it210_dgnl.model.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findAllByFullNameContainingIgnoreCaseOrPositionContainingIgnoreCase(
            String fullName, String position, Pageable pageable);
}
