import day.DayTest;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

class DayXXTest extends DayTest<List<String>, Integer> {
	private final String EXAMPLE = """INPUT""";

	protected DayXXTest() {
		super(new DayXX());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
				Arguments.of(0, EXAMPLE)
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
				Arguments.of(0, EXAMPLE)
		);
	}

	@Override
	protected Integer expectedPart1Outcome() {
		return 0;
	}

	@Override
	protected Integer expectedPart2Outcome() {
		return 0;
	}
}