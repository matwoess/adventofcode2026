package day;

import static java.lang.IO.println;

public interface Day<DATA, OUT> {
	DATA parseInput(String input);

	OUT part1(DATA data);

	OUT part2(DATA data);

	default void run(String inputFileName) {
		String input = Input.readInputFile(inputFileName);
		var data = parseInput(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1);
		var answer2 = part2(data);
		println("Answer 2: " + answer2);
	}
}
