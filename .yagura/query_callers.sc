@main def exec(cpgFile: String, symbol: String, limit: String) = {
  importCpg(cpgFile)
  val lim = try { limit.toInt } catch { case _: Exception => 50 }
  val results = cpg.method.name(symbol).caller.internal.dedup.l
  println("YAGURA_COUNT=" + results.size)
  results.take(lim).foreach { m =>
    val detail = m.signature.take(120).replace("\n", " ").replace("\t", " ")
    println("YAGURA_NODE\t" + m.filename + "\t" + m.lineNumber.getOrElse(0) + "\t" + m.name + "\t" + detail)
  }
}