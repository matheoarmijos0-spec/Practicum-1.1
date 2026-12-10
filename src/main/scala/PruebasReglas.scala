import utils.ReglasLimpieza

/**
 * Programa de prueba para verificar el catálogo de reglas de limpieza y validación (PFR-01).
 * Muestra por consola el resultado con entradas válidas e inválidas del dataset.
 */
object PruebasReglas {

  def main(args: Array[String]): Unit = {
    println("=== PRUEBAS DE REGLAS DE LIMPIEZA Y VALIDACIÓN (PFR-01) ===")

    // 1. Prueba validarId (Try)
    println("1. validarId('100')     -> " + ReglasLimpieza.validarId("100"))
    println("   validarId('-5')      -> " + ReglasLimpieza.validarId("-5"))

    // 2. Prueba validarMontoFinanciero (Option)
    println("2. validarMontoFinanciero('1350000') -> " + ReglasLimpieza.validarMontoFinanciero("1350000"))
    println("   validarMontoFinanciero('0')       -> " + ReglasLimpieza.validarMontoFinanciero("0"))

    // 3. Prueba validarDuracion (Either)
    println("3. validarDuracion('105') -> " + ReglasLimpieza.validarDuracion("105"))
    println("   validarDuracion('0')   -> " + ReglasLimpieza.validarDuracion("0"))

    // 4. Prueba validarFechaEstreno (Either)
    println("4. validarFechaEstreno('5/3/1998') -> " + ReglasLimpieza.validarFechaEstreno("5/3/1998"))
    println("   validarFechaEstreno('')         -> " + ReglasLimpieza.validarFechaEstreno(""))

    // 5. Prueba validarPopularidad (Try)
    println("5. validarPopularidad('2.964.103') -> " + ReglasLimpieza.validarPopularidad("2.964.103"))
    println("   validarPopularidad('abc')       -> " + ReglasLimpieza.validarPopularidad("abc"))

    // 6. Prueba validarPromedioVotos (Either)
    println("6. validarPromedioVotos('7.5')  -> " + ReglasLimpieza.validarPromedioVotos("7.5"))
    println("   validarPromedioVotos('15.0') -> " + ReglasLimpieza.validarPromedioVotos("15.0"))

    // 7. Prueba limpiarTextoOpcional (Option)
    println("7. limpiarTextoOpcional('A Disgrace to Criminals') -> " + ReglasLimpieza.limpiarTextoOpcional("A Disgrace to Criminals"))
    println("   limpiarTextoOpcional('   ')                     -> " + ReglasLimpieza.limpiarTextoOpcional("   "))

    // 8. Prueba validarCalificacionUsuario (Either)
    println("8. validarCalificacionUsuario('4.5') -> " + ReglasLimpieza.validarCalificacionUsuario("4.5"))
    println("   validarCalificacionUsuario('45')  -> " + ReglasLimpieza.validarCalificacionUsuario("45"))
    println("   validarCalificacionUsuario('0.0') -> " + ReglasLimpieza.validarCalificacionUsuario("0.0"))
  }
}
