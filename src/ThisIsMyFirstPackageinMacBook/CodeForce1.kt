package ThisIsMyFirstPackageinMacBook

fun main() {
    readLine()
    val coins = readLine()!!.split(" ").map { it.toInt() }.sortedDescending()
    val total = coins.sum()
    var sum = 0
    for (i in coins.indices) {
        sum += coins[i]
        if (sum * 2 > total) {
            println(i + 1)
            return
        }
    }
}