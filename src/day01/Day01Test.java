package day01;

import day.DayTest;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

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
				Arguments.of(186276, EXAMPLE)
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
				Arguments.of(193050, EXAMPLE)
		);
	}

	@Override
	protected Integer expectedPart1Outcome() {
		return 182499840;
	}

	@Override
	protected Integer expectedPart2Outcome() {
		return 138043584;
	}
}