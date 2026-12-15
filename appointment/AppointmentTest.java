//Author: Austin Phillips
//CS320 Project One: Appointment Service Unit Tests

package appointment;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

/**
* Unit tests for the Appointment class
*/
class AppointmentTest {
	private final String validId = "A1001";
	private final String validDescription = "Dentist checkup appointment";
	
	/** Returns a date slightly in the future for valid test cases. */
	private Date getFutureDate() {
		return new Date(System.currentTimeMillis() + 100000);
	}
	
	@Test
	void testValidAppointmentCreation() {
		Date futureDate = getFutureDate();
		Appointment appt = new Appointment(validId, futureDate, validDescription);
		
		assertEquals(validId, appt.getAppointmentId());
		assertEquals(futureDate, appt.getAppointmentDate());
		assertEquals(validDescription, appt.getDescription());
	}
	
	@Test
	void testAppointmentIdNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, getFutureDate(), validDescription);
		});
	}
	
	@Test
	void testAppointmentIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("APPT1234567890", getFutureDate(), validDescription);
		});
	}
	
	@Test
	void testAppointmentDateNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(validId, null, validDescription);
		});
	}
	
	@Test
	void testAppointmentDateInPast() {
		Date pastDate = new Date(System.currentTimeMillis() - 100000);
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(validId, pastDate, validDescription);
		});
	}
	
	@Test
	void testDescriptionNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(validId, getFutureDate(), null);
		});
	}
	
	@Test
	void testDescriptionTooLong() {
		String longDescription = "This description is intentionally made longer than fifty characters to trigger the validation error. 0987654321234567890.";
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(validId, getFutureDate(), longDescription);
		});
	}
}
