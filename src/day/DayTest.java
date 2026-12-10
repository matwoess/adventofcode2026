package day;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class DayTest<DATA, OUT> {
	protected final Day<DATA, OUT> day;
	final String dayClassName;

	protected DayTest(Day<DATA, OUT> day) {
		this.day = day;
		dayClassName = day.getClass().getSimpleName();
	}

	protected abstract Stream<Arguments> providePart1Examples();

	protected abstract Stream<Arguments> providePart2Examples();

	protected abstract OUT expectedPart1Outcome();

	protected abstract OUT expectedPart2Outcome();

	@ParameterizedTest
	@MethodSource("providePart1Examples")
	protected void part1Examples(OUT expected, String input) {
		runPart1(expected, input);
	}

	@Test
	protected void part1Solution() {
		runPart1(expectedPart1Outcome(), Input.getDayInputFromClassName(dayClassName));
	}

	private void runPart1(OUT expected, String input) {
		DATA data = day.parseInput(input);
		OUT actual = day.part1(data);
		Assertions.assertEquals(expected, actual);
	}


	@ParameterizedTest
	@MethodSource("providePart2Examples")
	protected void part2Examples(OUT expected, String input) {
		runPart2(expected, input);
	}

	@Test
	protected void part2Solution() {
		runPart2(expectedPart2Outcome(), Input.getDayInputFromClassName(dayClassName));
	}

	private void runPart2(OUT expected, String input) {
		DATA data = day.parseInput(input);
		OUT actual = day.part2(data);
		Assertions.assertEquals(expected, actual);
	}
}