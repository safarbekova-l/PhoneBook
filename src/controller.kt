package controller

import model.PhoneBookModel
import view.PhoneBookView

class PhoneBookController {

    private val model = PhoneBookModel()
    private val view = PhoneBookView()

    fun start() {
        while (true) {
            view.showMenu()
            val input = readLine() ?: continue
            handleCommand(input)
        }
    }

    private fun handleCommand(command: String) {
        when {
            command.startsWith("add") -> {
                val regex = """add\s+"(.+)"\s+"(.+)"""".toRegex()
                val match = regex.find(command)
                if (match != null) {
                    val (name, phone) = match.destructured
                    model.addContact(name, phone)
                    view.showMessage("Контакт добавлен.")
                } else {
                    view.showError("Ошибка")
                }
            }

            command == "list" -> {
                val contacts = model.getAllContacts()
                view.showContacts(contacts)
            }

            command.startsWith("search") -> {
                val name = command.removePrefix("search").trim().removeSurrounding("\"")
                val results = model.searchContact(name)
                view.showContacts(results)
            }

            command.startsWith("delete") -> {
                val name = command.removePrefix("delete").trim().removeSurrounding("\"")
                val removed = model.deleteContact(name)
                if (removed) view.showMessage("Удалено.")
                else view.showError("Контакт не найден.")
            }

            command == "exit" -> {
                view.showMessage("Выход.")
                System.exit(0)
            }

            else -> view.showError("Неизвестно")
        }
    }
}