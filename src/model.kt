package model

data class Contact(
    val name: String,
    val phone: String
)

class PhoneBookModel {

    private val contacts = mutableListOf<Contact>()

    fun addContact(name: String, phone: String) {
        contacts.add(Contact(name, phone))
    }

    fun getAllContacts(): List<Contact> {
        return contacts
    }

    fun searchContact(name: String): List<Contact> {
        return contacts.filter { it.name.contains(name, ignoreCase = true) }
    }

    fun deleteContact(name: String): Boolean {
        val removed = contacts.removeIf { it.name.equals(name, ignoreCase = true) }
        return removed
    }
}