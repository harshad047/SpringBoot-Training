package com.tss.hibernateDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSalaryAccountResponse {
	private int empId;
    private String name;
    private double salary;
    private SalaryAccountResponse salaryAccount;
}
