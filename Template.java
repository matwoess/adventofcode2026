package dayXX;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static java.lang.IO.println;

public class DayXX {
	void main() throws IOException {
		var input = Files.readAllLines(Path.of("inputs/dayXX.txt"));
		var data = preProcessData(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // ANSWER
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // ANSWER
	}

	private int part1(List<T> data) {
		return 0;
	}

	private int part2(List<T> data) {
		return 0;
	}

	private List<T> preProcessData(List<String> input) {
		return List.of();
	}
}
