fun main() {
    fun entries(input: List<String>): MutableSet<MutableMap.MutableEntry<Int, Int>> {
        val countMap = mutableMapOf<Int, Int>()
        input.map { it.toInt() }.forEach {
            countMap[it] = countMap.getOrDefault(it, 0) + 1
        }
        return countMap.entries
    }

    fun part1(input: List<String>): Int =
        entries(input).sortedByDescending { it.value }.take(3).let { (a, b, c) ->
            a.key * b.key * c.key
        }

    fun part2(input: List<String>): Int =
        entries(input).sortedBy { it.value }.take(3).let { (a, b, c) ->
            a.key * b.key * c.key
        }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
