package day05;

import day.DayTest;
import day.Input;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day05Test extends DayTest<List<Button>, Integer> {
	protected Day05Test() {
		super(new Day05());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(4268, "[9] [*9] [/2] [1->9] [oct] [bksp]")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(35332647, "[9] [*9] [/2] [1->9] [oct] [bksp]")
		);
	}

	@Override
	protected Stream<Arguments> providePart1Solution() {
		return Stream.of(Arguments.of(27797, Input.readInputFile("day05.txt")));
	}

	@Override
	protected Stream<Arguments> providePart2Solution() {
		return Stream.of(Arguments.of(37974037, Input.readInputFile("day05.txt")));
	}

	@Nested
	class ButtonsFunctionAsExpected {
		@Test
		void appendButton_replacesZeroOrAppends() {
			assertEquals("3", Button.of("[3]").apply("0"));
			assertEquals("33", Button.of("[3]").apply("3"));
			assertEquals("73", Button.of("[3]").apply("7"));
		}

		@Test
		void multiplyButton_multipliesByInteger() {
			assertEquals("0", Button.of("[*11]").apply("0"));
			assertEquals("1353", Button.of("[*11]").apply("123"));
			assertEquals("11", Button.of("[*11]").apply("1"));
		}

		@Test
		void divideButton_dividesWithRoundDown() {
			assertEquals("16", Button.of("[/7]").apply("118"));
			assertEquals("2", Button.of("[/7]").apply("16"));
		}

		@Test
		void replaceButton_replacesAllOccurrences() {
			assertEquals("808", Button.of("[1->8]").apply("101"));
			assertEquals("8", Button.of("[0->8]").apply("0"));
		}

		@Test
		void octalButton_replacesWithOctalRepresentation() {
			assertEquals("173", Button.of("[oct]").apply("123"));
			assertEquals("255", Button.of("[oct]").apply("173"));
		}

		@Test
		void backspaceButton_deletesFromRightOrZero() {
			assertEquals("2", Button.of("[bksp]").apply("26"));
			assertEquals("0", Button.of("[bksp]").apply("2"));
			assertEquals("0", Button.of("[bksp]").apply("0"));
		}
	}
}