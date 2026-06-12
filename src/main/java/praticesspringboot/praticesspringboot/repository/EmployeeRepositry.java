package praticesspringboot.praticesspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import praticesspringboot.praticesspringboot.entitiy.EmployeeEntity;

public interface employeeRepositry  extends JpaRepository<EmployeeEntity,Long> {
}
