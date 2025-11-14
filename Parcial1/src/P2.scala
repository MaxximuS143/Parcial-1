object P2 {
  def main(args: Array[String]): Unit ={
    def transformarCalificaciones(
                                   calificaciones: List[Double]
                                 )(politica: Double => Double): List[Double] =
      calificaciones.map(politica)
      
    val redondear: Double => Double = _.round.toDouble

    val bonificar: Double => Double = _ + 0.5
    val penalizarAltas: Double => Double = x => if (x > 9.0) x - 0.3 else x

    transformarCalificaciones(List(8.2, 9.7, 7.9))(redondear)
    transformarCalificaciones(List(8.2, 9.7, 7.9))(bonificar)
    transformarCalificaciones(List(8.2, 9.7, 7.9))(penalizarAltas)


  }
}
