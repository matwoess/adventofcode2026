package day01;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static day01.Day01.parseInput;
import static day01.Day01.part1;
import static day01.Day01.part2;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day01Test {
	private final Path INPUTS_FOLDER = Path.of("inputs");
	private final String EXAMPLE = """
		57
		57
		55
		57
		76
		78
		57
		45
		43
		78
		43
		76
		43
		78
		57
		45
		57
		76
		43
		43
		76""";

	@ParameterizedTest
	@MethodSource("providePart1Examples")
	void part1Examples(String input, int expected) {
		var data = parseInput(input);
		var result = part1(data);
		Assertions.assertEquals(expected, result);
	}


	@ParameterizedTest
	@MethodSource("providePart1Solution")
	void part1Solution(String input, int expected) {
		var data = parseInput(input);
		var result = part1(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Examples")
	void part2Examples(String input, int expected) {
		var data = parseInput(input);
		var result = part2(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Solution")
	void part2Solution(String input, int expected) {
		var data = parseInput(input);
		var result = part2(data);
		Assertions.assertEquals(expected, result);
	}

	private Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(EXAMPLE, 186276)
		);
	}

	private Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(EXAMPLE, 193050)
		);
	}

	private Stream<Arguments> providePart1Solution() throws IOException {
		return Stream.of(Arguments.of(Files.readString(INPUTS_FOLDER.resolve("day01.txt")), 182499840));
	}

	private Stream<Arguments> providePart2Solution() throws IOException {
		return Stream.of(Arguments.of(Files.readString(INPUTS_FOLDER.resolve("day01.txt")), 138043584));
	}
}