package ThisIsMyFirstPackageinMacBook

fun main() {
    val (n, k) = readLine()!!.split(" ").map { it.toLong() }
    val oddCount = (n + 1) / 2
    println(if (k <= oddCount) 2 * k - 1 else 2 * (k - oddCount))
}