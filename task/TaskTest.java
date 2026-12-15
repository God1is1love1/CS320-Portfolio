//Author: Austin Phillips
//CS320 Project One: Task Class Unit Tests

package task;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TaskTest {
	
	// Valid values used across multiple tests
	private final String validId = "T1001";
	private final String validName = "Homework";
	private final String validDescription = "Complete CS320 Task Service assignment";

	
	@Test
	void testValidTaskCreation() {
		Task task = new Task(validId, validName, validDescription);
		
		assertEquals(validId, task.getTaskId());
		assertEquals(validName, task.getName());
		assertEquals(validDescription, task.getDescription());
	}
	
	@Test
	void testTaskIdNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(null, validName, validDescription);
		});
	}
	
	@Test
	void testTaskIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("TASK123456789", validName, validDescription);
		});
	}
	@Test
	void testNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(validId, null, validDescription);
		});
	}
		
	@Test
	void testNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(validId, "ThisHereTaskNameIsVeryVeryLong", validDescription);
		});
	}
	
	@Test
	void testDescriptionTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(validId, validName, "Ttthhhiiiissss dddeesscriptttionnnn is made toooooooooo beee wayyyyyyyyy tooooooooooooooo long.....");
		});
	}
	
	@Test
	void testDescriptionNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(validId, validName, null);
		});
	}
	
	@Test
	void testSettersWithValidValues() {
		Task task = new Task(validId, validName, validDescription);
		
		task.setName("Project");
		task.setDescription("Finish Java testing project");
		
		assertEquals("Project", task.getName());
		assertEquals("Finish Java testing project", task.getDescription());
	}
	
	@Test
	void testSettersWithInvalidValues() {
		Task task = new Task(validId, validName, validDescription);
		
		assertThrows(IllegalArgumentException.class, () -> task.setName(null));
		assertThrows(IllegalArgumentException.class,
				() -> task.setName("ThisHereTaskNameIsVeryVeryLong"));
		
		assertThrows(IllegalArgumentException.class,
				() -> task.setDescription(null));
		
		assertThrows(IllegalArgumentException.class,
				() -> task.setDescription(
						"Ttthhhiiiissss dddeesscriptttionnnn is made toooooooooo beee wayyyyyyyyy tooooooooooooooo long....."));
	}
}
