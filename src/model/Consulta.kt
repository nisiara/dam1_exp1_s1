package model

class Consulta(
  val idConsulta: Int,
  val descripcion: String,
  val valorConsulta: Int,
  val estado: String,
  val mascota: Mascota,
){

  fun calcularTotalConsulta(): Double {
    val descuentoVacuna = if(descripcion == "Vacuna" && estado == "Finalizado") 0.10 else 0.0
    val descuentoControl = if(descripcion == "Control" && estado == "Finalizado") 0.15 else 0.0

    val descuento = if(descripcion == "Vacuna") descuentoVacuna else descuentoControl
    val costoConsultaConDescuento = valorConsulta - (valorConsulta * descuento)
    return costoConsultaConDescuento
  }

  fun resumenConsulta() {
    val totalConsulta = calcularTotalConsulta()

    println("")
    println("-------------- RESUMEN CONSULTA Nº${idConsulta} ----")
    println("-------------------------------------------------")
    println("Tutor: ${mascota.tutor.nombre}")
    println("Teléfono: ${mascota.tutor.telefono} - Correo Electrónico: ${mascota.tutor.email}")
    println("Mascota: ${mascota.nombre} - ${mascota.especie}")
    println("-------------------------------------------------")
    println("Motivo Consulta: $descripcion")
    println("Estado: $estado")
    println("-------------------------------------------------")
    println("El valor de la prestación es de: $$valorConsulta")
    if(descripcion == "Vacuna" && estado == "Finalizado"){
      println("Tienes un descuento de 10%")
    }
    if(descripcion == "Control" && estado == "Finalizado"){
      println("Tienes un descuento de 15%")
    }
    println("-------------------------------------------------")
    println("Total a pagar: $${totalConsulta.toInt()}")
  }
}