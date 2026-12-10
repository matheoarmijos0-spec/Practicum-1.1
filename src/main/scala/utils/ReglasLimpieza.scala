package utils

import scala.util.Try

/**
 * Entregable PFR-01 (Semana 9): Reglas de limpieza y validación.
 * Contiene funciones puras que utilizan Option, Either y Try para validar
 * y limpiar los problemas reales detectados en pi_movies_complete.csv.
 */
object ReglasLimpieza {

  // Regla 1: Validar el identificador de la película (id) usando Try
  // Verifica que el texto se pueda convertir a entero y que sea mayor a cero.
  def validarId(valor: String): Try[Int] = {
    Try {
      val numero = valor.trim.toInt
      if (numero > 0) numero
      else throw new IllegalArgumentException("El ID debe ser mayor a 0")
    }
  }

  // Regla 2: Validar presupuesto o recaudación (budget / revenue) usando Option
  // En el dataset, el 75.65% de budget y 77.20% de revenue tienen valor 0 (no reportado).
  // Si es 0 o negativo o no es número, devuelve None; si es mayor a 0, devuelve Some(valor).
  def validarMontoFinanciero(valor: String): Option[Long] = {
    Try(valor.trim.toLong).toOption.filter(monto => monto > 0)
  }

  // Regla 3: Validar la duración en minutos (runtime) usando Either
  // En el dataset hay 9 valores vacíos y 104 en cero, además de extremos.
  // Se acepta un rango razonable entre 1 y 600 minutos.
  def validarDuracion(valor: String): Either[String, Int] = {
    val limpio = valor.trim
    if (limpio.isEmpty) {
      Left("Duración vacía")
    } else {
      Try(limpio.toDouble.toInt).toOption match {
        case Some(minutos) if minutos >= 1 && minutos <= 600 =>
          Right(minutos)
        case Some(minutos) =>
          Left(s"Duración fuera de rango (1-600 min): $minutos")
        case None =>
          Left(s"Formato de duración inválido: $limpio")
      }
    }
  }

  // Regla 4: Validar y normalizar la fecha de estreno (release_date) usando Either
  // En el dataset hay 3,466 fechas en formato D/M/YYYY, 8 en YYYY-MM-DD y 6 vacías.
  // Convierte las fechas válidas al estándar ISO YYYY-MM-DD.
  def validarFechaEstreno(valor: String): Either[String, String] = {
    val limpio = valor.trim
    if (limpio.isEmpty) {
      Left("Fecha de estreno vacía")
    } else if (limpio.contains("/")) {
      val partes = limpio.split("/")
      if (partes.length == 3) {
        val diaOpt  = Try(partes(0).toInt).toOption
        val mesOpt  = Try(partes(1).toInt).toOption
        val anioOpt = Try(partes(2).toInt).toOption
        (diaOpt, mesOpt, anioOpt) match {
          case (Some(d), Some(m), Some(a)) if d >= 1 && d <= 31 && m >= 1 && m <= 12 && a >= 1888 && a <= 2030 =>
            Right(f"$a%04d-$m%02d-$d%02d")
          case _ =>
            Left(s"Valores de fecha fuera de rango: $limpio")
        }
      } else {
        Left(s"Formato D/M/YYYY incorrecto: $limpio")
      }
    } else if (limpio.contains("-")) {
      val partes = limpio.split("-")
      if (partes.length == 3 && Try(partes(0).toInt).isSuccess) {
        Right(limpio)
      } else {
        Left(s"Formato ISO incorrecto: $limpio")
      }
    } else {
      Left(s"Formato de fecha desconocido: $limpio")
    }
  }

  // Regla 5: Limpiar y validar popularidad (popularity) usando Try
  // En el dataset, 1,746 registros tienen múltiples puntos por formato regional de Excel
  // (ej. "2.964.103" en lugar de "2.964103"). Si tiene más de un punto, se deja solo el primero.
  def validarPopularidad(valor: String): Try[Double] = {
    Try {
      val limpio = valor.trim.replace(",", ".")
      val partes = limpio.split("\\.")
      val normalizado = if (partes.length > 2) {
        partes.head + "." + partes.tail.mkString("")
      } else {
        limpio
      }
      val resultado = normalizado.toDouble
      if (resultado >= 0.0) resultado
      else throw new IllegalArgumentException("La popularidad no puede ser negativa")
    }
  }

  // Regla 6: Validar promedio de votos TMDb (vote_average) usando Either
  // Debe ser un número decimal dentro de la escala de 0.0 a 10.0.
  def validarPromedioVotos(valor: String): Either[String, Double] = {
    Try(valor.trim.toDouble).toOption match {
      case Some(nota) if nota >= 0.0 && nota <= 10.0 =>
        Right(nota)
      case Some(nota) =>
        Left(s"Promedio fuera de escala (0.0 a 10.0): $nota")
      case None =>
        Left(s"Valor no numérico en vote_average: $valor")
    }
  }

  // Regla 7: Validar textos opcionales (tagline, homepage, overview, poster_path) usando Option
  // Si el texto está vacío o solo tiene espacios, devuelve None; si tiene contenido, Some(texto).
  def limpiarTextoOpcional(valor: String): Option[String] = {
    if (valor == null) None
    else {
      val limpio = valor.trim
      if (limpio.isEmpty) None else Some(limpio)
    }
  }

  // Regla 8: Validar calificación individual de usuario en ratings (rating) usando Either
  // La escala válida de MovieLens es de 0.5 a 5.0 estrellas.
  // En los cortes de línea de Excel aparecieron 142 casos sin punto decimal (ej. 30 -> 3.0, 45 -> 4.5).
  def validarCalificacionUsuario(valor: String): Either[String, Double] = {
    Try(valor.trim.toDouble).toOption match {
      case Some(r) if r >= 0.5 && r <= 5.0 =>
        Right(r)
      case Some(r) if r >= 5.0 && r <= 50.0 && (r / 10.0) >= 0.5 && (r / 10.0) <= 5.0 =>
        Right(r / 10.0)
      case Some(r) =>
        Left(s"Calificación fuera de rango (0.5 - 5.0): $r")
      case None =>
        Left(s"Calificación no numérica: $valor")
    }
  }
}
