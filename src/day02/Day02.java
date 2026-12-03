package day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.lang.IO.println;

public class Day02 {
	void main() throws IOException {
		var input = readInput(Path.of("inputs/day02.txt"));
		var data = preProcessData(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // 3690
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // 6115
	}

	static String readInput(Path inputFile) throws IOException {
		return Files.readString(inputFile);
	}

	static int part1(List<Waypoint> program) {
		int sum = 0;
		Waypoint current = Waypoint.r;
		for (Waypoint next : program) {
			int distance = getDistance(next, current);
			sum += distance;
			current = next;
		}
		return sum;
	}

	static int part2(List<Waypoint> program) {
		int sum = 0;
		ArrayList<Waypoint> remaining = new ArrayList<>(program);
		Waypoint current = Waypoint.r;
		while (!remaining.isEmpty()) {
			if (remaining.contains(current)) {
				remaining.remove(current);
				sum += getDistance(current, current);
			} else {
				final Waypoint toCompare = current;
				Waypoint next = remaining.stream()
					.distinct()
					.max(Comparator.comparingInt(w -> getDistance(w, toCompare)))
					.get();
				remaining.remove(next);
				sum += getDistance(next, current);
				current = next;
			}
		}
		return sum;
	}

	static List<Waypoint> preProcessData(String input) {
		return Arrays.stream(input.split("")).map(Waypoint::valueOf).toList();
	}

	static int getDistance(Waypoint next, Waypoint current) {
		if (next.ordinal() == current.ordinal()) {
			return Waypoint.values().length;
		} else if (next.ordinal() > current.ordinal()) {
			return next.ordinal() - current.ordinal();
		} else {
			int rest = Waypoint.values().length - current.ordinal();
			return rest + next.ordinal();
		}
	}

	enum Waypoint {r, o, y, g, b, v}
}
