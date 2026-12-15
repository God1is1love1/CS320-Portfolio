//Author: Austin Phillips
//CS320 Project One: Contact Class Unit Tests
package contact;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {
	
	// Valid values used across multiple tests
	private final String validId = "A1001";
	private final String validFirst = "Austin";
	private final String validLast = "Phillips";
	private final String validPhone = "5551234567";
	private final String validAddress = "12 Oak Ridge Lane";
	
	@Test
	void testValidContactCreation() {
		Contact contact = new Contact(validId, validFirst, validLast, validPhone, validAddress);
		
		assertEquals(validId, contact.getContactId());
		assertEquals(validFirst, contact.getFirstName());
		assertEquals(validLast, contact.getLastName());
		assertEquals(validPhone, contact.getPhone());
		assertEquals(validAddress, contact.getAddress());
	}
	
	@Test
	void testContactIdNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, validFirst, validLast, validPhone, validAddress);
		});
	}
	
	@Test
	void testContactIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("ID1234567890", validFirst, validLast, validPhone, validAddress);
		});
	}
	
	@Test
	void testFirstNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, "FirstNameIsTooLong", validLast, validPhone, validAddress);
		});
	}
	@Test
	void testFirstNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, null, validLast, validPhone, validAddress);
		});
	}
		
	@Test
	void testLastNameTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, "LastNameIsTooLong", validPhone, validAddress);
		});
	}
	
	@Test
	void testLastNameNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, null, validPhone, validAddress);
		});
	}
	
	@Test
	void testPhoneNotTenDigits() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, validLast, "12345", validAddress);
		});
	}
	
	@Test
	void testPhoneContainsLetters() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, validLast, "55512ABC67", validAddress);
		});
	}
	
	@Test
	void testPhoneNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, validLast, null, validAddress);
		});
	}
	
	@Test
	void testAddressTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, validLast, validPhone, "This address is definitely longer than thirty characters");
		});
	}
	
	@Test
	void testAddressNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(validId, validFirst, validLast, validPhone, null);
		});
	}
	
	@Test
	void testSettersWithValidValues() {
		Contact contact = new Contact(validId, validFirst, validLast, validPhone, validAddress);
		
		contact.setFirstName("Jordan");
		contact.setLastName("Lee");
     contact.setPhone("9998887777");
     contact.setAddress("88 Pine Street");
     
     assertEquals("Jordan", contact.getFirstName());
     assertEquals("Lee", contact.getLastName());
     assertEquals("9998887777", contact.getPhone());
     assertEquals("88 Pine Street", contact.getAddress());
	}
	
	@Test
	void testSettersWithInvalidValues() {
		Contact contact = new Contact(validId, validFirst, validLast, validPhone, validAddress);
		
		assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("NameTooLongX"));
		assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
		assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
		assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
	}
}
