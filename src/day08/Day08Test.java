package day08;

import day.DayTest;
import day.Input;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

class Day08Test extends DayTest<PasswordSpec, String> {
	protected Day08Test() {
		super(new Day08());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
				Arguments.of("dceacbed", """
						Seed: abcde
						Password start: 60
						Password length: 8""")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
				Arguments.of("", "value")
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of("jcmdfshfthmdftjc", Input.readInputFile("day08.txt")));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(0, Input.readInputFile("day08.txt")));
	}
}