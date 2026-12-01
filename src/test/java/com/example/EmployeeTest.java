package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

class EmployeeTest {

    @Test
    void constructorStoresEmployeeInformation() {
        // create an employee with the given information
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        assertEquals("Alice", employee.getName());
        assertEquals(101, employee.getId());
        assertEquals(3, employee.getSkillLevel());
        assertTrue(employee.isOnSchedule());
        assertFalse(employee.isWorking());
        assertFalse(employee.hasTasks());
    }

    @Test
    void employeeInformationCanBeUpdated() {
        // update the employee information
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        employee.setName("Alicia");
        employee.setId(111);
        employee.setSkillLevel(4);
        employee.setOnSchedule(false);
        employee.setWorking(true);

        assertEquals("Alicia", employee.getName());
        assertEquals(111, employee.getId());
        assertEquals(4, employee.getSkillLevel());
        assertFalse(employee.isOnSchedule());
        assertTrue(employee.isWorking());
    }

    @Test
    void assigningAndRemovingTaskUpdatesEmployeeTaskStatus() {
        // verify that employee task tracking stays updated
        Employee employee = new EmployeeImp("Alice", 101, 3, true);
        Task task = new TaskImp("Wash dishes", 30, 2);

        employee.addTask(task);
        assertTrue(employee.hasTasks());

        employee.removeTask(task);
        assertFalse(employee.hasTasks());
    }

    @Test
    void employeeAvailabilityDependsOnScheduleAndWorkingStatus() {
        // verify unavailable employees cannot receive tasks
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee unscheduled = new EmployeeImp("Bob", 102, 3, false);
        Employee working = new EmployeeImp("Cara", 103, 3, true);
        working.setWorking(true);

        task.assignEmployee(unscheduled);
        assertFalse(unscheduled.hasTasks());
        assertEquals("UNASSIGNED", task.getStateName());

        task.assignEmployee(working);
        assertFalse(working.hasTasks());
        assertEquals("UNASSIGNED", task.getStateName());
    }

    @Test
    void employeeTaskListCanBeRetrievedAndPreventsDuplicates() {
        // verify the employee task list contains one copy of each task
        Employee employee = new EmployeeImp("Alice", 101, 3, true);
        Task task = new TaskImp("Wash dishes", 30, 2);

        employee.addTask(task);
        employee.addTask(task);

        assertEquals(1, employee.getTaskManager().getTasks().size());
        assertSame(task, employee.getTaskManager().getTasks().get(0));
    }

    @Test
    void employeeImplementationExtendsEmployee() {
        // verify employee implementation inherits from employee
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        assertTrue(employee instanceof Employee);
        assertEquals(Employee.class, EmployeeImp.class.getSuperclass());
    }
    
    @Test
	void employeeListIncludesScheduledAndUnscheduledEmployees() {
		Employee scheduled = new EmployeeImp("John", 1, 3, true);
		Employee unscheduled = new EmployeeImp("Mike", 2, 2, false);

		List<Employee> employees = Arrays.asList(scheduled, unscheduled);

		List<Employee> displayed = EmployeeDashboard.getEmployeesForDisplay(employees);

		assertEquals(2, displayed.size());
		assertTrue(displayed.contains(scheduled));
		assertTrue(displayed.contains(unscheduled));
	}
}
