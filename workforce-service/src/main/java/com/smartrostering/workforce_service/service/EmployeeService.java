package com.smartrostering.workforce_service.service;


import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartrostering.workforce_service.dto.EmployeeRequest;
import com.smartrostering.workforce_service.dto.EmployeeResponse;
import com.smartrostering.workforce_service.entity.Employee;
import com.smartrostering.workforce_service.exception.ConflictException;
import com.smartrostering.workforce_service.exception.ResourceNotFoundException;
import com.smartrostering.workforce_service.repository.EmployeeRepository;



@Service
@Transactional
public class EmployeeService {
    private static final String EMAIL_UNIQUE_INDEX = "uq_employee_business_email";   // created in V4

    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public EmployeeResponse createEmployee(EmployeeRequest req) {
        if (repo.existsByBusinessIdAndEmailIgnoreCase(req.businessId(), req.email()))
            throw emailConflict();
        Employee emp = new Employee();
        apply(emp, req);
        return EmployeeResponse.from(save(emp));
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployee(Long id) { return EmployeeResponse.from(findEmployeebyId(id)); }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> listEmployee(Long businessId, boolean active, Pageable p) {
        return repo.findByBusinessIdAndActive(businessId, active, p).map(EmployeeResponse::from);
    }

    public EmployeeResponse updateEmployee(Long id, EmployeeRequest req) {
        Employee emp = findEmployeebyId(id);
        if (repo.existsByBusinessIdAndEmailIgnoreCaseAndIdNot(req.businessId(), req.email(), id))
            throw emailConflict();
        apply(emp, req);
        return EmployeeResponse.from(save(emp));
    }

    public void deactivate(Long id) { findEmployeebyId(id).setActive(false); }   // soft delete

    private Employee findEmployeebyId(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee", id));
    }
    // Flushes now so @PreUpdate has run, and so a simultaneous duplicate becomes a 409 instead of a 500
    private Employee save(Employee emp) {
        try {
            return repo.saveAndFlush(emp);
        } catch (DataIntegrityViolationException ex) {
            if (ex.getCause() instanceof ConstraintViolationException cve
                    && EMAIL_UNIQUE_INDEX.equals(cve.getConstraintName()))
                throw emailConflict();
            throw ex;
        }
    }
    private static ConflictException emailConflict() {
        return new ConflictException("Email already used in this business");
    }
    private void apply(Employee emp, EmployeeRequest r) {
        emp.setBusinessId(r.businessId()); emp.setFullName(r.fullName()); emp.setEmail(r.email());
        emp.setEmploymentType(r.employmentType()); emp.setDateOfBirth(r.dateOfBirth());
        emp.setStartDate(r.startDate()); emp.setBaseHourlyRate(r.baseHourlyRate());
        emp.setMaxWeeklyHours(r.maxWeeklyHours());
    }
}