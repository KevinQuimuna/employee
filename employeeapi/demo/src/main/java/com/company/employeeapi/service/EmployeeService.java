package com.company.employeeapi.service;

import com.company.employeeapi.dto.EmployeeRequestDTO;
import com.company.employeeapi.dto.EmployeeResponseDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de servicio para la lógica de negocio de Employee
 */
public interface EmployeeService {

    /**
     * Crea un nuevo empleado
     */
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);

    /**
     * Obtiene todos los empleados
     */
    List<EmployeeResponseDTO> getAllEmployees();

    /**
     * Obtiene un empleado por ID
     */
    EmployeeResponseDTO getEmployeeById(Long id);

    /**
     * Actualiza un empleado existente
     */
    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO employeeRequestDTO);

    /**
     * Elimina un empleado por ID
     */
    void deleteEmployee(Long id);

    /**
     * Obtiene empleados por estado
     */
    List<EmployeeResponseDTO> getEmployeesByStatus(String status);

    /**
     * Obtiene empleados por posición
     */
    List<EmployeeResponseDTO> getEmployeesByPosition(String position);

    /**
     * Busca empleados por nombre
     */
    List<EmployeeResponseDTO> searchEmployeesByName(String name);

    /**
     * Obtiene empleados con salario mayor o igual al especificado
     */
    List<EmployeeResponseDTO> getEmployeesBySalaryGreaterThan(BigDecimal salary);

    /**
     * Obtiene el salario promedio
     */
    BigDecimal getAverageSalary();

    /**
     * Cuenta empleados por posición
     */
    Long countEmployeesByPosition(String position);
}