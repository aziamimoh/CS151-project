package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskImpTest {

    @Test
    void newTaskStartsUnassigned() {
        // a new task should begin in the unassigned state
        TaskImp task = new TaskImp("Wash dishes", 30, 2);

        assertEquals("UNASSIGNED", task.getStateName());
        assertFalse(task.isAssigned());
        assertFalse(task.isDone());
        assertTrue(task.getAssignedEmployees().isEmpty());
    }

    @Test
    void eligibleEmployeeCanBeAssigned() {
        // an available employee with enough skill can take the task
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.assignEmployee(employee);

        assertEquals("ASSIGNED", task.getStateName());
        assertTrue(task.isAssigned());
        assertTrue(task.getAssignedEmployees().contains(employee));
        assertTrue(employee.hasTasks());
    }

    @Test
    void employeeNotOnScheduleCannotBeAssigned() {
        // employees must be scheduled before receiving a task
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, false);

        task.assignEmployee(employee);

        assertEquals("UNASSIGNED", task.getStateName());
        assertFalse(employee.hasTasks());
    }

    @Test
    void employeeWithInsufficientSkillCannotBeAssigned() {
        // employee skill must meet the task difficulty
        TaskImp task = new TaskImp("Prepare order", 20, 4);
        Employee employee = new EmployeeImp("Bob", 102, 2, true);

        task.assignEmployee(employee);

        assertEquals("UNASSIGNED", task.getStateName());
        assertFalse(employee.hasTasks());
    }

    @Test
    void employeeAlreadyWorkingCannotBeAssigned() {
        // an employee who is already working is unavailable
        TaskImp task = new TaskImp("Clean tables", 15, 1);
        Employee employee = new EmployeeImp("Cara", 103, 2, true);
        employee.setWorking(true);

        task.assignEmployee(employee);

        assertEquals("UNASSIGNED", task.getStateName());
    }

    @Test
    void taskCanMoveThroughFullLifecycle() {
        // verify assignment, starting, and completing a task
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.assignEmployee(employee);
        task.doTask(employee);

        assertEquals("IN_PROGRESS", task.getStateName());
        assertTrue(employee.isWorking());

        task.completeTask();

        assertEquals("COMPLETED", task.getStateName());
        assertTrue(task.isDone());
        assertFalse(employee.isWorking());
        assertFalse(employee.hasTasks());
        assertTrue(task.getAssignedEmployees().isEmpty());
    }

    @Test
    void onlyAssignedEmployeeCanStartTask() {
        // a different employee cannot start someone else's task
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee assigned = new EmployeeImp("Alice", 101, 3, true);
        Employee other = new EmployeeImp("Bob", 102, 3, true);

        task.assignEmployee(assigned);
        task.doTask(other);

        assertEquals("ASSIGNED", task.getStateName());
        assertFalse(other.isWorking());
        assertFalse(assigned.isWorking());
    }

    @Test
    void assignedTaskCanBeUnassigned() {
        // unassigning a task should release the employee
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.assignEmployee(employee);
        task.setAssigned(false);

        assertEquals("UNASSIGNED", task.getStateName());
        assertTrue(task.getAssignedEmployees().isEmpty());
        assertFalse(employee.hasTasks());
    }

    @Test
    void completedTaskCannotBeAssignedAgain() {
        // completed tasks should not return to an earlier state
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.assignEmployee(employee);
        task.doTask(employee);
        task.completeTask();
        task.assignEmployee(new EmployeeImp("Bob", 102, 3, true));

        assertEquals("COMPLETED", task.getStateName());
        assertTrue(task.isDone());
    }

    @Test
    void taskGettersAndSettersWork() {
        // verify that task information can be changed
        TaskImp task = new TaskImp("Wash dishes", 30, 2);

        task.setName("Clean kitchen");
        task.setLength(45);
        task.setDifficulty(4);

        assertEquals("Clean kitchen", task.getName());
        assertEquals(45, task.getLength());
        assertEquals(4, task.getDifficulty());
    }

    @Test
    void employeeTakenOffScheduleCannotStartAssignedTask() {
        // an assigned employee must still be scheduled when starting
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.assignEmployee(employee);
        employee.setOnSchedule(false);

        task.doTask(employee);

        assertEquals("ASSIGNED", task.getStateName());
        assertFalse(employee.isWorking());
    }

    @Test
    void invalidStateOperationsDoNotChangeTaskState() {
        // verify actions are ignored when the task is in the wrong state
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        task.doTask(employee);
        task.completeTask();
        assertEquals("UNASSIGNED", task.getStateName());

        task.assignEmployee(employee);
        task.assignEmployee(new EmployeeImp("Bob", 102, 3, true));
        task.completeTask();
        assertEquals("ASSIGNED", task.getStateName());

        task.doTask(employee);
        task.setAssigned(false);
        assertEquals("IN_PROGRESS", task.getStateName());
    }

    @Test
    void assignedEmployeeListIsReturnedAsSeparateList() {
        // verify changes to the returned list do not affect the task
        TaskImp task = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);
        task.assignEmployee(employee);

        task.getAssignedEmployees().clear();

        assertEquals(1, task.getAssignedEmployees().size());
        assertSame(employee, task.getAssignedEmployees().get(0));
    }

}
