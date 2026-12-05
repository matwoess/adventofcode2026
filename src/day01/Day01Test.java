package day01;

import day.DayTest;
import day.Input;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day01Test extends DayTest<List<Integer>, Integer> {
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

	protected Day01Test() {
		super(new Day01());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(EXAMPLE, 186276)
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(EXAMPLE, 193050)
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(Input.readInputFile("day01.txt"), 182499840));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(Input.readInputFile("day01.txt"), 138043584));
	}
}