object P3 {
  def main(args: Array[String]): Unit = {
    def generadorSaludo(fraseBase: String): String => String =
      nombre => s"$fraseBase, $nombre!"

    val saludoFormal = generadorSaludo("Buenos días")
    saludoFormal("Carlos") // "Buenos días, Carlos!"
  }
}