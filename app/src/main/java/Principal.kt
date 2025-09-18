fun main() {
    val agenda = Agenda()
    var salir = false

    while (!salir) {
        println("\n--- Menu ---")
        println("1. Agregar contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion: ")

        val opcion = readLine()?.toIntOrNull()

        when (opcion) {
            1 -> {
                print("Nombre: ")
                val nombre = readLine() ?: ""
                print("Telefono: ")
                val telefono = readLine() ?: ""
                agenda.agregarContacto(nombre, telefono)
            }
            2 -> agenda.mostrarTodosLosContactos()
            3 -> {
                print("Nombre a buscar: ")
                val nombre = readLine() ?: ""
                val contacto = agenda.buscarContacto(nombre)
                if (contacto != null) {
                    println("Contacto encontrado: $contacto")
                } else {
                    println("No existe ese contacto")
                }
            }
            4 -> {
                println("Saliendo...")
                salir = true
            }
            else -> println("Opcion no valida, intenta otra vez")
        }
    }
}