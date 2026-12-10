package day03;

import day.DayTest;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class Day03Test extends DayTest<String[][], Integer> {
	protected Day03Test() {
		super(new Day03());
	}

	@Override
	protected Stream<Arguments> providePart1Examples() {
		return Stream.of(
				Arguments.of(1, """
						#...#
						.....
						.....
						.....
						#...#"""),
				Arguments.of(1, """
						.#..#
						.....
						.....
						.#..#
						....."""),
				Arguments.of(1, """
						.....
						.....
						.##..
						.##..
						....."""),
				Arguments.of(1, """
						#.###
						.##.#
						##.##
						.#.#.
						.##.#"""),
				Arguments.of(2, """
						#..#
						.##.
						.##.
						#..#"""),
				Arguments.of(2, """
						#...#
						.....
						..#.#
						.....
						#.#.#"""),
				Arguments.of(2, """
						#...#..
						.......
						..#...#
						.......
						#...#..
						.......
						..#...#"""),
				Arguments.of(2, """
						.##..
						.##.#
						.....
						#.##.
						..##."""),
				Arguments.of(5, """
						#.#.#
						.....
						#.#.#
						.....
						#.#.#"""),
				Arguments.of(30, """
						#####
						#####
						#####
						#####
						#####""")
		);
	}

	@Override
	protected Stream<Arguments> providePart2Examples() {
		return Stream.of(
				Arguments.of(1, """
						#...#
						.....
						.....
						.....
						#...#"""),
				Arguments.of(1, """
						.#...
						....#
						.....
						#....
						...#."""),
				Arguments.of(1, """
						..#..
						.....
						#...#
						.....
						..#.."""),
				Arguments.of(1, """
						....#..
						.......
						#......
						.......
						......#
						.......
						..#...."""),
				Arguments.of(6, """
						#..#..#
						.......
						.......
						#..#..#
						.......
						.......
						#..#..#"""),
				Arguments.of(6, """
						..#....
						....#..
						.#....#
						...#...
						#....#.
						..#....
						....#.."""),
				Arguments.of(5, """
						#.###
						.##.#
						##.##
						.#.#.
						.##.#"""),
				Arguments.of(196, """
						#######
						#######
						#######
						#######
						#######
						#######
						#######""")
		);
	}

	@Override
	protected Integer expectedPart1Outcome() {
		return 398;
	}

	@Override
	protected Integer expectedPart2Outcome() {
		return 2076;
	}
}