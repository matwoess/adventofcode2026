package day;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class DayTest<DATA, OUT> {
	protected final Day<DATA, OUT> day;

	protected DayTest(Day<DATA, OUT> day) {
		this.day = day;
	}

	@ParameterizedTest
	@MethodSource({"providePart1Examples", "providePart1Solution"})
	protected void part1Examples(OUT expected, String input) {
		DATA data = day.parseInput(input);
		OUT actual = day.part1(data);
		Assertions.assertEquals(expected, actual);
	}


	@ParameterizedTest
	@MethodSource({"providePart2Examples", "providePart2Solution"})
	protected void part2Examples(OUT expected, String input) {
		DATA data = day.parseInput(input);
		OUT actual = day.part2(data);
		Assertions.assertEquals(expected, actual);
	}

	protected abstract Stream<Arguments> providePart1Examples();

	protected abstract Stream<Arguments> providePart2Examples();

	protected abstract Stream<Arguments> providePart1Solution();

	protected abstract Stream<Arguments> providePart2Solution();
}