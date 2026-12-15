//Author: Austin Phillips
//CS320 Project One: Appointment Class

package appointment;
import java.util.Date;

/**
* Represents an appointment with a unique ID, date, and description.
* The appointment ID is immutable after creation
*/
public class Appointment {
	
	private final String appointmentId;
	private Date appointmentDate;
	private String description;
	
	/**
	 * Creates a new Appointment.
	 * @throws IllegalArgumentException if any field is invalid
	 */
	public Appointment(String appointmentId, Date appointmentDate, String description) {
		if (appointmentId == null || appointmentId.length() > 10) {
			throw new IllegalArgumentException("Invalid appointment ID");
		}
		if (appointmentDate == null || appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("invalid appointment date");
		}
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
		
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.description = description;
	}
	
	// Getters
	public String getAppointmentId() {
		return appointmentId;
	}
	
	public Date getAppointmentDate() {
		return appointmentDate;
	}
	
	public String getDescription() {
		return description;
	}
}
