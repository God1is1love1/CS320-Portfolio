//Author: Austin Phillips
//CS320 Project One: Appointment Class Unit Tests

package appointment;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

/** 
* Unit tests for the AppointmentService class.
*/
class AppointmentServiceTest {
	private AppointmentService service;
	
	@BeforeEach
	void setUp() {
		service = new AppointmentService();
	}
	
	/** Returns a date slightly in the future for valid test cases. */
	private Date getFutureDate() {
		return new Date(System.currentTimeMillis() + 100000);
	}
	
	@Test
	void testAddSingleAppointment() {
		Appointment appt = new Appointment("A1001", getFutureDate(), "Annual physical");
     service.addAppointment(appt);
     
     Appointment retrieved = service.getAppointment("A1001");
     assertEquals("Annual physical", retrieved.getDescription());
	}
	
	@Test
	void testAddMultipleAppointments() {
		Appointment appt1 = new Appointment("A1001", getFutureDate(), "Annual physical");
		Appointment appt2 = new Appointment("A1002", getFutureDate(), "Dental cleaning");
		
		service.addAppointment(appt1);
		service.addAppointment(appt2);
		
		assertEquals("Annual physical", service.getAppointment("A1001").getDescription());
		assertEquals("Dental cleaning", service.getAppointment("A1002").getDescription());
	}
	@Test
	void testAddDuplicateIdThrowsException() {
		Appointment appt1 = new Appointment("A1001", getFutureDate(), "Annual physical");
		Appointment appt2 = new Appointment("A1001", getFutureDate(), "Dental cleaning");
		
		service.addAppointment(appt1);
		
		assertThrows(IllegalArgumentException.class, () -> {
			service.addAppointment(appt2);
		});
	}
	
	@Test
	void testDeleteAppointment() {
		Appointment appt = new Appointment("A1001", getFutureDate(), "Annual physical");
		
		service.addAppointment(appt);
		
		service.deleteAppointment("A1001");
		
		assertThrows(IllegalArgumentException.class, () -> {
			service.getAppointment("A1001");
		});
	}
	
	@Test
	void testDeleteNonExistingAppointmentThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteAppointment("MISSING");
		});
	}
}