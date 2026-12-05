package dayXX;

import day.DayTest;
import day.Input;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

class DayXXTest extends DayTest<List<String>, Integer> {
	protected DayXXTest() {
		super(new DayXX());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(0, "value")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(0, "value")
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(0, Input.readInputFile("dayXX.txt")));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(0, Input.readInputFile("dayXX.txt")));
	}
}