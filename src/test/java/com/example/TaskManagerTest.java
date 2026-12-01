package com.example;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class TaskManagerTest {

    @Test
    void addsTaskAndPreventsDuplicate() {
        // the same task should not be added more than once
        TaskManager manager = new TaskManager();
        Task task = new TaskImp("Wash dishes", 30, 2);

        manager.addTask(task);
        manager.addTask(task);
        manager.addTask(null);

        assertEquals(1, manager.getTasks().size());
    }

    @Test
    void removesTask() {
        // verify that a task can be removed
        TaskManager manager = new TaskManager();
        Task task = new TaskImp("Wash dishes", 30, 2);
        manager.addTask(task);

        manager.removeTask(task);

        assertTrue(manager.getTasks().isEmpty());
    }

    @Test
    void searchesByNameWithoutCaseSensitivity() {
        // task name searches should ignore capitalization
        TaskManager manager = new TaskManager();
        Task dishes = new TaskImp("Wash Dishes", 30, 2);
        manager.addTask(dishes);

        assertEquals(List.of(dishes), manager.searchByName("wash dishes"));
    }

    @Test
    void searchesByLengthAndDifficulty() {
        // verify searches using task length and difficulty
        TaskManager manager = new TaskManager();
        Task first = new TaskImp("Wash dishes", 30, 2);
        Task second = new TaskImp("Prepare food", 45, 4);

        manager.addTask(first);
        manager.addTask(second);

        assertEquals(List.of(first), manager.searchByLength(30));
        assertEquals(List.of(second), manager.searchByDifficulty(4));
    }

    @Test
    void searchesByAssignedAndDoneStatus() {
        // verify that tasks can be filtered by their current status
        TaskManager manager = new TaskManager();
        Task unassigned = new TaskImp("Wash dishes", 30, 2);
        Task assigned = new TaskImp("Prepare food", 45, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);

        assigned.assignEmployee(employee);
        manager.addTask(unassigned);
        manager.addTask(assigned);

        assertEquals(List.of(assigned), manager.searchByAssigned(true));
        assertEquals(List.of(unassigned), manager.searchByAssigned(false));
        assertTrue(manager.searchByDone(true).isEmpty());
    }

    @Test
    void availableTasksExcludeAssignedAndCompletedTasks() {
        // only unassigned and unfinished tasks should be available
        TaskManager manager = new TaskManager();
        Task available = new TaskImp("Wash dishes", 30, 2);
        Task assigned = new TaskImp("Prepare food", 45, 2);

        assigned.assignEmployee(new EmployeeImp("Alice", 101, 3, true));
        manager.addTask(available);
        manager.addTask(assigned);

        assertEquals(List.of(available), manager.getAvailableTasks());
    }

    @Test
    void getTasksReturnsSeparateList() {
        // changing the returned list should not change the manager
        TaskManager manager = new TaskManager();
        Task task = new TaskImp("Wash dishes", 30, 2);
        manager.addTask(task);

        List<Task> returned = manager.getTasks();
        returned.clear();

        assertEquals(1, manager.getTasks().size());
    }

    @Test
    void searchesForCompletedTasks() {
        // verify completed tasks can be found by done status
        TaskManager manager = new TaskManager();
        Task completed = new TaskImp("Wash dishes", 30, 2);
        Employee employee = new EmployeeImp("Alice", 101, 3, true);
        completed.assignEmployee(employee);
        completed.doTask(employee);
        completed.completeTask();
        manager.addTask(completed);

        assertEquals(List.of(completed), manager.searchByDone(true));
        assertTrue(manager.searchByAssigned(false).contains(completed));
        assertTrue(manager.getAvailableTasks().isEmpty());
    }

}
