fun main() {
	val loop = "roygbv"
	var currentIndex = 0
	var prevChar: Char? = null

	fun reset() {
		currentIndex = 0
		prevChar = 'r'
	}

	fun resetTo(char: Char) {
		currentIndex = loop.indexOf(char)
		prevChar = char
	}

	fun stepTo(char: Char): Int {
		var distance = 0

		if (prevChar == char) {
			currentIndex++
			distance++
		}

		if (currentIndex >= loop.length) {
			currentIndex = 0
		}

		while (loop[currentIndex] != char) {
			currentIndex++
			distance++

			if (currentIndex >= loop.length) {
				currentIndex = 0
			}
		}

		prevChar = char

		return distance
	}

	fun part1(input: List<String>): Int {
		reset()

		return input.first().fold(0) { acc, char ->
			acc + stepTo(char)
		}
	}

	val testInputs = listOf(readInput("Day02_test1"), readInput("Day02_test2"), readInput("Day02_test3"), readInput("Day02_test4"))
	val testResults = listOf(16, 11, 30, 35)

	testInputs.forEachIndexed { index, input ->
		reset()

		val actual = part1(input)
		val expected = testResults[index]

		check(actual == expected)
	}

	reset()

	val input = readInput("Day02")
	part1(input).println()

	// Part 2

	fun part2(input: List<String>): Int {
		reset()

		val sourceProgram = input.first().toMutableList()
		val targetProgram = mutableListOf<Char>()
		var availableInstructions = sourceProgram.toSet()

		fun nextFurthest(char: Char): Int {
			val distanceMapping = availableInstructions.map {
				resetTo(char)

				it to stepTo(it)
			}

			val res = distanceMapping.maxBy {
				it.second
			}

			return sourceProgram.indexOf(res.first)
		}

		while (sourceProgram.isNotEmpty()) {
			targetProgram.add(sourceProgram.removeAt(nextFurthest(targetProgram.lastOrNull() ?: 'r')))

			availableInstructions = sourceProgram.toSet()
		}

		return part1(listOf(targetProgram.joinToString("")))
	}

	val testInputs2 = listOf(readInput("Day02_test5"), readInput("Day02_test6"), readInput("Day02_test7"))
	val testResults2 = listOf(32, 33, 55, 103)

	testInputs2.forEachIndexed { index, input ->
		reset()

		val actual = part2(input)
		val expected = testResults2[index]

		check(actual == expected)
	}

	part2(input).println()
}
