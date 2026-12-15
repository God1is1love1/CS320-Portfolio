//Author: Austin Phillips
//CS320 Project One: Task Class

package task;
public class Task {
	private final String taskId;    // Final because it cannot be updated
	private String name;
	private String description;
	
	// Constructor
	public Task(String taskId, String name, String description) {
		
		// Validate taskId
		if (taskId == null || taskId.length() > 10) {
			throw new IllegalArgumentException("Invalid task ID");
		}
		
		// Validate name
		if (name == null || name.length() > 20) {
			throw new IllegalArgumentException("Invalid name");
		}
		
		// Validate description
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
		
		this.taskId = taskId;
		this.name = name;
		this.description = description;
	}
	
	// Getters
	public String getTaskId() {
		return taskId;
	}
	
	public String getName() {
		return name;
	}
	
	public String getDescription() {
		return description;
	}
	
	// Setters for updatable fields
	public void setName(String name) {
		if(name == null || name.length() > 20) {
			throw new IllegalArgumentException("Invalid name");
		}
		this.name = name;
	}
	
	public void setDescription(String description) {
		if(description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
		this.description = description;
	}


}
