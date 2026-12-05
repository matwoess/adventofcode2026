package day;

public interface Day<DATA, OUT> {
	DATA parseInput(String input);

	OUT part1(DATA data);

	OUT part2(DATA data);
}
