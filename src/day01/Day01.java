package day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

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

	private List<Integer> preProcessData(List<String> input) {
		return input.stream().map(Integer::parseInt).toList();
	}

	private int part1(List<Integer> ids) {
		var sortedIds = getSortedIds(ids);
		return sortedIds.subList(sortedIds.size() - 3, sortedIds.size()).stream()
				.reduce(1, (acc, val) -> acc * val);
	}

	private int part2(List<Integer> ids) {
		var sortedIds = getSortedIds(ids);
		return sortedIds.subList(0, 3).stream()
				.reduce(1, (acc, val) -> acc * val);
	}

	private static List<Integer> getSortedIds(List<Integer> ids) {
		Map<Integer, Long> counts = ids.stream()
				.collect(Collectors.groupingBy(id -> id, Collectors.counting()));
		return counts.entrySet().stream()
				.sorted(Comparator.comparingLong(Map.Entry::getValue))
				.mapToInt(Map.Entry::getKey)
				.boxed()
				.toList();
	}
}
