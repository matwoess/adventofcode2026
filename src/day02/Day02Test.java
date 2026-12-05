package day02;

import day.DayTest;
import day.Input;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day02Test extends DayTest<List<Waypoint>, Integer> {
	protected Day02Test() {
		super(new Day02());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of("obbvb", 16),
			Arguments.of("roygbv", 11),
			Arguments.of("vbgyor", 30),
			Arguments.of("vvvvvv", 35)
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of("rybryb", 32),
			Arguments.of("vrvbvg", 33),
			Arguments.of("groovyyoyo", 55),
			Arguments.of("roygbvroygbvroygbv", 103)
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(Input.readInputFile("day02.txt"), 3690));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(Input.readInputFile("day02.txt"), 6115));
	}
}