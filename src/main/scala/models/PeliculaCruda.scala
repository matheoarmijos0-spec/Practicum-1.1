package models

/**
 * Representa un registro básico de película leído del archivo CSV.
 * Criterio C4: Uso de PascalCase para case class y camelCase para atributos.
 */
case class PeliculaCruda(
  id: String,
  imdbId: String,
  title: String,
  adult: String,
  budget: String,
  revenue: String,
  runtime: String,
  releaseDate: String,
  popularity: String,
  voteAverage: String,
  voteCount: String,
  originalLanguage: String,
  status: String
)
