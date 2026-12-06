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
		int sum = 0;
		Map<String, List<Button>> reached = new HashMap<>();
		reached.put("0", List.of()); // no button pushes count too but does not add to sum
		for (int k = 1; k <= 3; k++) {
			List<List<Button>> variants = new ArrayList<>();
			permutations(data, k, new ArrayList<>(), variants);
			for (List<Button> variant : variants) {
				String state = "0";
				for (Button b : variant) {
					state = b.apply(state);
				}
				if (!reached.containsKey(state)) {
					sum += Integer.parseInt(state);
					reached.put(state, variant);
				}
			}
		}
		List<Map.Entry<String, List<Button>>> variants = reached.entrySet().stream()
			.sorted(Comparator.comparingInt(e -> Integer.parseInt(e.getKey())))
			.toList();
		variants.forEach(IO::println);
		return sum;
	}

	public Integer part2(List<Button> data) {
		int sum = 0;
		return sum;
	}

	static void permutations(List<Button> buttons, int k, List<Button> cur, List<List<Button>> out) {
		if (cur.size() == k) {
			out.add(List.copyOf(cur));
			return;
		}
		for (int i = 0; i < buttons.size(); i++) {
			cur.add(buttons.get(i));
			permutations(buttons, k, cur, out);
			cur.removeLast();
		}
	}
}
