package day02;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.stream.Stream;

import static day02.Day02.preProcessData;
import static day02.Day02.readInput;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day02Test {
	private final Path EXAMPLES_FOLDER = Path.of("examples");
	private final Path INPUTS_FOLDER = Path.of("inputs");

	@ParameterizedTest
	@MethodSource("providePart1Examples")
	void part1Examples(Path inputFile, int expected) throws IOException {
		var data = preProcessData(readInput(inputFile));
		var result = Day02.part1(data);
		Assertions.assertEquals(expected, result);
	}


	@ParameterizedTest
	@MethodSource("providePart1Solution")
	void part1Solution(Path inputFile, int expected) throws IOException {
		var data = preProcessData(readInput(inputFile));
		var result = Day02.part1(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Examples")
	void part2Examples(Path inputFile, int expected) throws IOException {
		var data = preProcessData(readInput(inputFile));
		var result = Day02.part2(data);
		Assertions.assertEquals(expected, result);
	}

	@ParameterizedTest
	@MethodSource("providePart2Solution")
	void part2Solution(Path inputFile, int expected) throws IOException {
		var data = preProcessData(readInput(inputFile));
		var result = Day02.part2(data);
		Assertions.assertEquals(expected, result);
	}

	private Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_1.txt"), 16),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_2.txt"), 11),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_3.txt"), 30),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_4.txt"), 35)
		);
	}

	private Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_5.txt"), 32),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_6.txt"), 33),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_7.txt"), 55),
			Arguments.of(EXAMPLES_FOLDER.resolve("day02_8.txt"), 103)
		);
	}

	private Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(INPUTS_FOLDER.resolve("day02.txt"), 3690));
	}

	private Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(INPUTS_FOLDER.resolve("day02.txt"), 6115));
	}
}