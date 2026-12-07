package day05;

import day.DayTest;
import day.Input;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.Arguments;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day05Test extends DayTest<List<Button>, Integer> {
	private static final String EXAMPLE_INPUT = "[9] [*9] [/2] [1->9] [oct] [bksp]";

	protected Day05Test() {
		super(new Day05());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
			Arguments.of(4268, EXAMPLE_INPUT)
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
			Arguments.of(35332647, EXAMPLE_INPUT)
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

	@Test
	void stateForAtMost3ButtonPressesMatch() {
		List<Button> buttons = day.parseInput(EXAMPLE_INPUT);
		Map<String, List<Button>> reached = Day05.getReachableStates(buttons, 3, (_, _) -> true);
		List<Map.Entry<String, List<Button>>> sortedEntries = reached.entrySet().stream()
			.sorted(Comparator.comparingInt(e -> Integer.parseInt(e.getKey())))
			.toList();
		String outputString = sortedEntries.stream()
			.map(entry -> entry.getKey() + ": "
				+ (entry.getValue().isEmpty()
				? "(no buttons pushed)"
				: entry.getValue().stream().map(Button::toString).collect(Collectors.joining(""))))
			.collect(Collectors.joining("\n"));
		assertEquals("""
				0: (no buttons pushed)
				1: [9][oct][bksp]
				2: [9][/2][/2]
				4: [9][/2]
				5: [9][oct][/2]
				8: [9][*9][bksp]
				9: [9]
				11: [9][oct]
				13: [9][oct][oct]
				36: [9][/2][*9]
				40: [9][*9][/2]
				49: [9][9][/2]
				81: [9][*9]
				89: [9][*9][1->9]
				99: [9][9]
				119: [9][oct][9]
				121: [9][*9][oct]
				143: [9][9][oct]
				729: [9][*9][*9]
				819: [9][*9][9]
				891: [9][9][*9]
				999: [9][9][9]""",
			outputString);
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