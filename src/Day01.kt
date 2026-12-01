fun main() {
	fun sortedContainers(input: List<String>) = input.groupingBy { it }.eachCount().map {
		it.value to it.key
	}.sortedBy {
		it.first
	}

	fun part1(input: List<String>): Int {
		return sortedContainers(input).takeLast(3).fold(1) { acc, pair ->
			acc * pair.second.toInt()
		}
	}

	fun part2(input: List<String>): Int {
		return sortedContainers(input).take(3).fold(1) { acc, pair ->
			acc * pair.second.toInt()
		}
	}

	val testInput = readInput("Day01_test")
	check(part1(testInput) == 186276)
	check(part2(testInput) == 193050)

	val input = readInput("Day01")
	part1(input).println()
	part2(input).println()
}
