//Author Austin Phillips
//CS320 Project One: Contact Service Class

package contact;
import java.util.HashMap;
import java.util.Map;

public class ContactService {
	
	// Stores contacts using the contact ID as the key
	private Map<String, Contact> contactMap = new HashMap<>();
	
	// Adds a new contact if the ID is unique
	public void addContact(Contact newContact) {
		if (newContact == null) {
			throw new IllegalArgumentException("Contact cannot be null");
		}
		String id = newContact.getContactId();
		if (contactMap.containsKey(id)) {
			throw new IllegalArgumentException("Duplicate contact ID");
		}
		contactMap.put(id,  newContact);
	}
	
	// Removes a contact by its ID
	public void deleteContact(String contactId) {
		if (contactId == null || !contactMap.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contactMap.remove(contactId);
	}
	
	// Updates the first name of an existing contact
	public void updateFirstName(String contactId, String newFirstName) {
		Contact contact = findContact(contactId);
		contact.setFirstName(newFirstName);
	}
	
	// Updates the last name of an existing contact
	public void updateLastName(String contactId, String newLastName) {
		Contact contact = findContact(contactId);
		contact.setLastName(newLastName);;
	}
	
	// Updates the phone number of an existing contact
	public void updatePhone(String contactId, String newPhone) {
		Contact contact = findContact(contactId);
		contact.setPhone(newPhone);
	}
	
	// Updates the address of an existing contact
	public void updateAddress(String contactId, String newAddress) {
		Contact contact = findContact(contactId);
		contact.setAddress(newAddress);;
	}
	
	// Returns the contact with the given ID
	public Contact getContact(String contactId) {
		return findContact(contactId);
	}
	
	// Private helper used by the update and get methods
	private Contact findContact(String contactId) {
		if (contactId == null || !contactMap.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact not found");
		}
		return contactMap.get(contactId);
	}
}