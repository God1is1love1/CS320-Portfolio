//Author:: Austin Phillips
//CS320 Project One: Contact Service Unit Tests

package contact;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
	
	private ContactService service;
	
	// Runs before every test to give each test a fresh service
	@BeforeEach
	void setUp() {
		service = new ContactService();
	}
	
	@Test
	void testAddSingleContact() {
		Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
		service.addContact(contact);;
		
		Contact retrieved = service.getContact("C1001");
		assertEquals("Maya", retrieved.getFirstName());
		assertEquals("Brooks", retrieved.getLastName());
	}
	
	@Test
	void testAddMultipleContacts() {
		Contact contact1 = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
		Contact contact2 = new Contact("C1002", "Liam", "Hayes", "5551237890", "19 Maple Dr");
		
		service.addContact(contact1);
		service.addContact(contact2);
     
     assertEquals("Maya", service.getContact("C1001").getFirstName());
     assertEquals("Liam", service.getContact("C1002").getFirstName());
	}
	
	@Test
	void testAddDuplicateIdThrowsException() {
		Contact contact1 = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
		Contact contact2 = new Contact("C1001", "Liam", "Hayes", "5551237890", "19 Maple Dr");
		
		service.addContact(contact1);
		
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(contact2);
		});
	}
	
	@Test
	void testDeleteContact() {
		Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
		service.addContact(contact);;
		
		service.deleteContact("C1001");
		
		assertThrows(IllegalArgumentException.class, () -> {
			service.getContact("C1001");
		});
	}
	@Test
	void testDeleteNonExistentContactThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("MISSING");
		});
	}
	
	@Test
 void testUpdateFirstName() {
     Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
     service.addContact(contact);

     service.updateFirstName("C1001", "Ava");
     assertEquals("Ava", service.getContact("C1001").getFirstName());
 }

 @Test
 void testUpdateLastName() {
 	Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
     service.addContact(contact);
     
     service.updateLastName("C1001", "Reed");
     assertEquals("Reed", service.getContact("C1001").getLastName());
 }
 
 @Test
 void testUpdatePhone() {
 	Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
 	service.addContact(contact);
 	
 	service.updatePhone("C1001", "5550001122");
 	assertEquals("5550001122", service.getContact("C1001").getPhone());
 }
 
 @Test
 void testUpdateAddress() {
 	Contact contact = new Contact("C1001", "Maya", "Brooks", "5559876543", "45 Cedar Ave");
 	service.addContact(contact);
 	
 	service.updateAddress("C1001", "77 Willow Court");
 	assertEquals("77 Willow Court", service.getContact("C1001").getAddress());
 }
 
 @Test
 void testUpdateNonExistentContactThrowsException() {
 	assertThrows(IllegalArgumentException.class, () -> {
 		service.updateFirstName("MISSING", "Test");
 	});
 }
}