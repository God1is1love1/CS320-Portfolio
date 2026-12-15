//Author: Austin Phillips
//CS320 Project One: Task Service Unit Tests

package task;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskServiceTest {
	
	private TaskService service;
 
	// Runs before every test to give each test a fresh service
	@BeforeEach
	void setUp() {
		service = new TaskService();
		}
	
	@Test
	void testAddSingleTask() {
		Task task = new Task("T1001", "Homework", "Complete CS320 assignment");

		service.addTask(task);

		Task retrieved = service.getTask("T1001");
		assertEquals("Homework", retrieved.getName());
		assertEquals("Complete CS320 assignment", retrieved.getDescription());
 }

	@Test
	void testAddMultipleTasks() {
		Task task1 = new Task("T1001", "Homework", "Complete CS320 assignment");
		Task task2 = new Task("T1002", "Project", "Finish Java project");

		service.addTask(task1);
		service.addTask(task2);

		assertEquals("Homework", service.getTask("T1001").getName());
		assertEquals("Project", service.getTask("T1002").getName());
 }

	@Test
	void testAddDuplicateIdThrowsException() {
		Task task1 = new Task("T1001", "Homework", "Complete CS320 assignment");
		Task task2 = new Task("T1001", "Project", "Finish Java project");

		service.addTask(task1);

		assertThrows(IllegalArgumentException.class, () -> {
			service.addTask(task2);
		});
 }

	@Test
	void testDeleteTask() {
		Task task = new Task("T1001", "Homework", "Complete CS320 assignment");

		service.addTask(task);
		service.deleteTask("T1001");

		assertThrows(IllegalArgumentException.class, () -> {
			service.getTask("T1001");
     });
 }

	@Test
	void testDeleteNonExistentTaskThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteTask("MISSING");
     });
 }

	@Test
	void testUpdateName() {
		Task task = new Task("T1001", "Homework", "Complete CS320 assignment");

		service.addTask(task);

		service.updateName("T1001", "Project");

		assertEquals("Project", service.getTask("T1001").getName());
	}

	@Test
	void testUpdateDescription() {
		Task task = new Task("T1001", "Homework", "Complete CS320 assignment");

		service.addTask(task);

		service.updateDescription("T1001", "Finish Java project");

		assertEquals("Finish Java project",
				service.getTask("T1001").getDescription());
 }

	@Test
	void testUpdateNonExistentTaskThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateName("MISSING", "Project");
     });
 }
}