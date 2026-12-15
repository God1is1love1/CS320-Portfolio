//Author: Austin Phillips
//CS320 Project One: Appointment Service Class

package appointment;
import java.util.HashMap;
import java.util.Map;

/**
* Service class for managing appointments in memory.
* Supports adding and deleting appointments by unique ID.
*/

public class AppointmentService {
	private Map<String, Appointment> appointmentMap = new HashMap<>();
	
	/**
	 * Adds a new appointment if the ID is unique.
	 * @throws IllegalArgumentException if the appointment is null or the ID already exists
	 */
	public void addAppointment(Appointment appointment) {
		if (appointment == null) {
			throw new IllegalArgumentException("Appointment cannot be null");
		}
		String id = appointment.getAppointmentId();
		if (appointmentMap.containsKey(id)) {
			throw new IllegalArgumentException("Duplicate appointment ID");
		}
		appointmentMap.put(id, appointment);
	}
	
	/**
	 * Deletes an appointment by its ID.
	 * @throws IllegalArgumentException if the ID is null or not found.
	 */
	public void deleteAppointment(String appointmentId) {
		if (appointmentId == null || !appointmentMap.containsKey(appointmentId)) {
			throw new IllegalArgumentException("Appointment not found");
		}
		appointmentMap.remove(appointmentId);
	}
	
	/**
	 * Retrieves an appointment by its ID.
	 * @throws IllegalArgumentException if the ID is null or not found.
	 */
	public Appointment getAppointment(String appointmentId) {
		if (appointmentId == null || !appointmentMap.containsKey(appointmentId)) {
			throw new IllegalArgumentException("Appointment not found");
		}
		return appointmentMap.get(appointmentId);
	}
}
