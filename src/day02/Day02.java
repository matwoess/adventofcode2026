package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static java.lang.IO.println;
import static java.lang.Math.abs;

public class Day02 {
	void main() throws IOException {
		var input = Files.readString(Path.of("inputs/day02.txt"));
		var data = preProcessData(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // 3690
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // ANSWER
	}

	private int part1(List<Waypoint> program) {
		println(program);
		int sum = 0;
		Waypoint current = Waypoint.r;
		for (Waypoint next : program) {
			if (next.ordinal() == current.ordinal()) {
				sum += Waypoint.values().length;
			} else if (next.ordinal() > current.ordinal()) {
				sum += next.ordinal() - current.ordinal();
			} else {
				int rest = Waypoint.values().length - current.ordinal();
				sum += rest + next.ordinal();
			}
			current = next;
		}
		return sum;
	}

	private int part2(List<Waypoint> program) {
		return 0;
	}

	private List<Waypoint> preProcessData(String input) {
		return Arrays.stream(input.split("")).map(Waypoint::valueOf).toList();
	}

	enum Waypoint {r, o, y, g, b, v}
}
