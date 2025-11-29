package com.company.employeeapi.repository;

import com.company.employeeapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para operaciones de base de datos de Employee
 * Extiende JpaRepository para operaciones CRUD automáticas
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Busca empleados por estado
     */
    List<Employee> findByStatus(String status);

    /**
     * Busca empleados por posición
     */
    List<Employee> findByPosition(String position);

    /**
     * Busca empleados por nombre (case-insensitive)
     */
    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    /**
     * Busca empleados con salario mayor o igual al especificado
     */
    List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary);

    /**
     * Busca empleados con salario entre dos valores
     */
    List<Employee> findBySalaryBetween(BigDecimal minSalary, BigDecimal maxSalary);

    /**
     * Verifica si existe un empleado con el nombre completo especificado
     */
    boolean existsByFirstNameAndLastName(String firstName, String lastName);

    /**
     * Query personalizada para buscar empleados activos
     */
    @Query("SELECT e FROM Employee e WHERE e.status = 'ACTIVE'")
    List<Employee> findAllActiveEmployees();

    /**
     * Query personalizada para obtener estadísticas de salario
     */
    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.status = 'ACTIVE'")
    BigDecimal getAverageSalary();

    /**
     * Cuenta empleados por posición
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.position = :position")
    Long countByPosition(@Param("position") String position);
}