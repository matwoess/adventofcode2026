package day05;

import day.Day;

import java.util.*;
import java.util.stream.Stream;

public class Day05 implements Day<List<Button>, Integer> {
	void main() {
		run("day05.txt");
	}

	@Override
	public List<Button> parseInput(String input) {
		return Stream.of(input.split(" ")).map(Button::of).toList();
	}

	@Override
	public Integer part1(List<Button> data) {
		Map<String, List<Button>> reached = new HashMap<>();
		reached.put("0", List.of()); // no button pushes count too but does not add to sum
		for (int k = 1; k <= 3; k++) {
			permutations(data, k, new ArrayList<>(), "0", reached);
		}
		List<Map.Entry<String, List<Button>>> variants = reached.entrySet().stream()
			.sorted(Comparator.comparingInt(e -> Integer.parseInt(e.getKey())))
			.toList();
		variants.forEach(IO::println);
		return reached.keySet().stream().mapToInt(Integer::parseInt).sum();
	}

	public Integer part2(List<Button> data) {
		int sum = 0;
		return sum;
	}

	static void permutations(
		List<Button> buttons,
		int k,
		List<Button> cur,
		String state,
		Map<String, List<Button>> reached
	) {
		if (cur.size() == k) {
			if (!reached.containsKey(state)) {
				reached.put(state, List.copyOf(cur));
			}
			return;
		}
		for (int i = 0; i < buttons.size(); i++) {
			Button button = buttons.get(i);
			cur.add(button);
			permutations(buttons, k, cur, button.apply(state), reached);
			cur.removeLast();
		}
	}
}
