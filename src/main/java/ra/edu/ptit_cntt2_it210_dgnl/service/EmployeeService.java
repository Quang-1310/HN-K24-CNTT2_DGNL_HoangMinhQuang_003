package ra.edu.ptit_cntt2_it210_dgnl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it210_dgnl.model.entity.Employee;
import ra.edu.ptit_cntt2_it210_dgnl.repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public Page<Employee> getAll(String keyword, Pageable pageable) {
        if (keyword != null && !keyword.isEmpty()) {
            return employeeRepository.findAllByFullNameContainingIgnoreCaseOrPositionContainingIgnoreCase(keyword, keyword, pageable);
        }
        return employeeRepository.findAll(pageable);
    }

    public void save(Employee employee) {
        employeeRepository.save(employee);
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }
}
