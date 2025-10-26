import model.Consulta
import model.Mascota
import model.Tutor

class Veterinaria {

  fun aplicacion(){

    println("")
    println("---------------------------------------")
    println("----- BIENVENIDO A LA VETERINARIA -----")
    println("---------------------------------------")
    
    println("")
    println("----------- DATOS DEL TUTOR -----------")
    print("Nombre del tutor: ")
    val nombreTutor = readln().orEmpty().ifBlank { "Tutor desconocido" }
    print("Teléfono de contacto: ")
    val telefono = readln().orEmpty().ifBlank { "No tiene número telefónico" }
    print("Correo electrónico: ")
    val email = readln().orEmpty().ifBlank { "Tutor sin correo electrónico" }

    val tutor = Tutor(nombreTutor, telefono, email);

    println("")
    println("--------- DATOS DE LA MASCOTA ---------")
    print("Ingrese el nombre de la mascota: ")
    val nombreMascota = readln().orEmpty().ifBlank { "Mascota sin nombre" }
    print("Especie mascota: ")
    val especie = readln().orEmpty().ifBlank { "Especie no especificada" }

    val mascota = Mascota(nombreMascota, especie, tutor)

    println("")
    println("----------- DATOS CONSULTA -----------")
    var opcionConsulta: Int? = null
    do {
      println("Ingresa el tipo de consulta")
      println("[1]Vacuna [2]Control [3]Otro")

      val inputConsulta = readln()
      try {
        opcionConsulta = inputConsulta.toInt()
        if (opcionConsulta !in 1..3) {
          println("Ingresa el número correspondiente al tipo de consulta (1 - 2 o 3).")
        }
      } catch (e: NumberFormatException) {
        println("Ingresa solo números válidos (1 - 2 o 3), no letras.")
        opcionConsulta = null
      }
    } while (opcionConsulta == null || opcionConsulta !in 1..3)

    val descripcion = when (opcionConsulta) {
      1 -> "Vacuna"
      2 -> "Control"
      3 -> "Otro"
      else -> "Tratamiento desconocido"
    }

    var opcionEstado: Int? = null
    do {
      println("Ingresa el estado de la consulta:")
      println("[1]Incompleto [2]Finalizado")

      val inputEstado = readln()
      try {
        opcionEstado = inputEstado.toInt()
        if (opcionEstado !in 1..2) {
          println("Ingresa el número correspondiente al estado de la consulta (1 ó 2).")
        }
      } catch (e: NumberFormatException) {
        println("Ingresa solo números válidos (1 ó 2), no letras.")
        opcionEstado = null
      }
    } while (opcionEstado == null || opcionEstado !in 1..2)

    val estado = when (opcionEstado) {
      1 -> "Incompleto"
      2 -> "Finalizado"
      else -> "Estado desconocido"
    }

    val valorConsulta = when (opcionConsulta) {
      1 -> 15000
      2 -> 10000
      else -> 10000
    }

    val consulta = Consulta(1, descripcion, valorConsulta, estado, mascota);

    consulta.resumenConsulta()
  }
}