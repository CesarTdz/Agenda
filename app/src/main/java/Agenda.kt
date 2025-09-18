class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String) {
        val nuevo = Contacto(nombre, telefono)
        contactos.add(nuevo)
        println("El contacto a sido agregado.")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.size == 0) {
            println("No hay contactos guardados.")
        } else {
            println("Lista de contactos:")
            var i = 1
            for (c in contactos) {
                println("$i. Nombre: ${c.nombre} - Telefono: ${c.telefono}")
                i++
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (c in contactos) {
            if (c.nombre.equals(nombre, ignoreCase = true)) {
                return c
            }
        }
        return null
    }
}