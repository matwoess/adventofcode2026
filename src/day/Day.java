package day;

public interface Day<DATA, OUT> {
	DATA parseInput(String input);

	OUT part1(DATA data);

	OUT part2(DATA data);

	default void run() {
		String input = Input.getDayInputFromClassName(this.getClass().getSimpleName());
		var data = parseInput(input);
		var answer1 = part1(data);
		IO.println("Answer 1: " + answer1);
		var answer2 = part2(data);
		IO.println("Answer 2: " + answer2);
	}
}
