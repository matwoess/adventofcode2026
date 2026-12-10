package day08;

import day.DayTest;
import org.junit.jupiter.params.provider.Arguments;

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
				Arguments.of("edebcaac", """
						Seed: abcde
						Password start: 60
						Password length: 8""")
		);
	}

	@Override
	protected String expectedPart1Outcome() {
		return "jcmdfshfthmdftjc";
	}

	@Override
	protected String expectedPart2Outcome() {
		throw new UnsupportedOperationException("not implemented");
	}
}