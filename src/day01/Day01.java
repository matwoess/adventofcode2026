package day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static java.lang.IO.println;

public class Day01 {
	void main() throws IOException {
		var input = Files.readAllLines(Path.of("inputs/day01.txt"));
		var data = preProcessData(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // 182499840
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // 138043584
	}

	private int part1(List<Integer> labels) {
		var sortedOccurrences = getSortedOccurrences(labels);
		int o1 = sortedOccurrences.getLast().getKey();
		int o2 = sortedOccurrences.get(sortedOccurrences.size() - 2).getKey();
		int o3 = sortedOccurrences.get(sortedOccurrences.size() - 3).getKey();
		return o1 * o2 * o3;
	}

	private static List<Map.Entry<Integer, Integer>> getSortedOccurrences(List<Integer> labels) {
		Map<Integer, Integer> occurrences = new HashMap<>();
		for (Integer label : labels) {
			int newCount = occurrences.getOrDefault(label, 0) + 1;
			occurrences.put(label, newCount);
		}
		return occurrences.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList();
	}

	private int part2(List<Integer> labels) {
		var sortedOccurrences = getSortedOccurrences(labels);
		return sortedOccurrences.getFirst().getKey() *
				sortedOccurrences.get(1).getKey() *
				sortedOccurrences.get(2).getKey();
	}

	private List<Integer> preProcessData(List<String> input) {
		return input.stream().map(Integer::parseInt).toList();
	}
}
