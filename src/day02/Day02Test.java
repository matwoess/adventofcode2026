package day02;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static day02.Day02.parseInput;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day02Test {
	private final Path INPUTS_FOLDER = Path.of("inputs");

	@ParameterizedTest
	@MethodSource("providePart1Examples")
	void part1Examples(String input, int expected) {
		var data = parseInput(input);
		var result = Day02.part1(data);
		Assertions.assertEquals(expected, result);
	}


	@ParameterizedTest
	@MethodSource("providePart1Solution")
	void part1Solution(String input, int expected) {
		var data = parseInput(input);
		var result = Day02.part1(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Examples")
	void part2Examples(String input, int expected) {
		var data = parseInput(input);
		var result = Day02.part2(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Solution")
	void part2Solution(String input, int expected) {
		var data = parseInput(input);
		var result = Day02.part2(data);
		Assertions.assertEquals(expected, result);
	}

	private Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of("obbvb", 16),
			Arguments.of("roygbv", 11),
			Arguments.of("vbgyor", 30),
			Arguments.of("vvvvvv", 35)
		);
	}

	private Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of("rybryb", 32),
			Arguments.of("vrvbvg", 33),
			Arguments.of("groovyyoyo", 55),
			Arguments.of("roygbvroygbvroygbv", 103)
		);
	}

	private Stream<Arguments> providePart1Solution() throws IOException {
		return Stream.of(Arguments.of(Files.readString(INPUTS_FOLDER.resolve("day02.txt")), 3690));
	}

	private Stream<Arguments> providePart2Solution() throws IOException {
		return Stream.of(Arguments.of(Files.readString(INPUTS_FOLDER.resolve("day02.txt")), 6115));
	}
}