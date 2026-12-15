//Author Austin Phillips
//CS320 Project One: Task Service Class

package task;
import java.util.HashMap;
import java.util.Map;

public class TaskService {
	
	// Stores tasks using the task ID as the key
	private Map<String, Task> taskMap = new HashMap<>();
	
	// Adds a new task if the ID is unique
	public void addTask(Task newTask) {
		if (newTask == null) {
			throw new IllegalArgumentException("Task cannot be null");
		}
		
		String id = newTask.getTaskId();
		
		if (taskMap.containsKey(id)) {
			throw new IllegalArgumentException("Duplicate task ID");
		}
		
		taskMap.put(id,  newTask);
	}
	
	// Removes a task by its ID
	public void deleteTask(String taskId) {
		if (taskId == null || !taskMap.containsKey(taskId)) {
			throw new IllegalArgumentException("task not found");
		}
		taskMap.remove(taskId);
	}
	
	// Updates name of an existing task
	public void updateName(String taskId, String newName) {
		Task task = findTask(taskId);
		task.setName(newName);
	}
	
	// Updates the description of an existing task
	public void updateDescription(String taskId, String newDescription) {
		Task task = findTask(taskId);
		task.setDescription(newDescription);
	}
	
	// Returns the task with the given ID
	public Task getTask(String taskId) {
		return findTask(taskId);
	}
	
	// Private helper used by the update and get methods
	private Task findTask(String taskId) {
		if (taskId == null || !taskMap.containsKey(taskId)) {
			throw new IllegalArgumentException("Task not found");
		}
		return taskMap.get(taskId);
	}
}