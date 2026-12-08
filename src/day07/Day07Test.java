package day07;

import day.DayTest;
import day.Input;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day07Test extends DayTest<List<Location>, String> {
	protected Day07Test() {
		super(new Day07());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
				Arguments.of("10185,13797", """
						A is at 10606,13707
						B is +17,-161 from A
						C is -91,+60 from D
						E is at 10379,13888
						G is +0,-0 from H
						SHOVEL is between F and C
						F is at 9960,13817
						D is between E and B""")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
				Arguments.of("0", """
						A is at 10606,13707
						B is +17,-161 from A
						C is -91,+60 from D
						E is at 10379,13888
						G is +0,-0 from H
						SHOVEL is between F and C
						F is at 9960,13817
						D is between E and B""")
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of("14998,12951", Input.readInputFile("day07.txt")));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of("0", Input.readInputFile("day07.txt")));
	}

	@Nested
	class LocationParsing {
		@Test
		void parsesAbsoluteLocationsCorrectly() {
			assertEquals(new Location.Absolute("X", new Coordinates(123, 456)), Location.of("X is at 123,456"));
		}

		@Test
		void parsesRelativeLocationsCorrectly() {
			assertEquals(new Location.Relative("Y", "X", new Coordinates(-2, +8)), Location.of("Y is -2,+8 from X"));
		}

		@Test
		void parsesBetweenLocationCorrectly() {
			assertEquals(new Location.Between("Z", "X", "Y"), Location.of("Z is between X and Y"));
		}
	}
}