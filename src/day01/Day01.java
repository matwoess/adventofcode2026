package day01;

import day.Day;

import java.util.*;
import java.util.stream.Collectors;

public class Day01 implements Day<List<Integer>, Integer> {
	void main() {
		run("inputs/day01.txt");
	}

	@Override
	public List<Integer> parseInput(String input) {
		return input.lines().map(Integer::parseInt).toList();
	}

	@Override
	public Integer part1(List<Integer> ids) {
		var sortedIds = getSortedIds(ids);
		return sortedIds.subList(sortedIds.size() - 3, sortedIds.size()).stream()
			.reduce(1, (acc, val) -> acc * val);
	}

	@Override
	public Integer part2(List<Integer> ids) {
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
