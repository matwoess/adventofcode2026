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
			Arguments.of(16, "obbvb"),
			Arguments.of(11, "roygbv"),
			Arguments.of(30, "vbgyor"),
			Arguments.of(35, "vvvvvv")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(32, "rybryb"),
			Arguments.of(33, "vrvbvg"),
			Arguments.of(55, "groovyyoyo"),
			Arguments.of(103, "roygbvroygbvroygbv")
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(3690, Input.readInputFile("day02.txt")));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(6115, Input.readInputFile("day02.txt")));
	}
}