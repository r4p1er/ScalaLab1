@main
def main(): Unit = {
  val text = scala.io.StdIn.readLine("Введите текст: ")

  val words = text
    .split("\\W+")
    .filter(_.nonEmpty)

  val grouped = words.groupBy(_.head.toLower)

  val maxCount = grouped.values.map(_.size).max

  val mostPopular = grouped.filter(_._2.size == maxCount)

  println(s"Самые популярные первые буквы (встречаются $maxCount раз):")
  mostPopular.foreach { case (letter, ws) =>
    println(s"Буква '$letter': ${ws.mkString(", ")}")
  }
}