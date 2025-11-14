object P1 {
  def main(args: Array[String]): Unit ={
    def myMethod(datos : List[Double]) : Double = {
      val promedio = datos.sum / datos.size
      val sumaCuadrados = datos.map(n => math.pow(n - promedio, 2)).sum
      math.sqrt(sumaCuadrados / datos.size)
    }
  }
}
