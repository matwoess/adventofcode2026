package day05;

import day.Day;

import java.util.*;
import java.util.function.BiPredicate;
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
	public Integer part1(List<Button> buttons) {
		Map<String, List<Button>> reached = getReachableStates(buttons, 3, (_, _) -> true);
		return reached.keySet().stream().mapToInt(Integer::parseInt).sum();
	}

	public Integer part2(List<Button> buttons) {
		Map<String, List<Button>> reached = getReachableStates(buttons, Integer.MAX_VALUE,
			(s, saved) -> s.length() <= 4 && !saved.containsKey(s));
		return reached.keySet().stream().mapToInt(Integer::parseInt).sum();
	}

	static Map<String, List<Button>> getReachableStates(List<Button> buttons, int maxButtons,
	                                                    BiPredicate<String, Map<String, List<Button>>> newStateCond) {
		Map<String, List<Button>> reached = new HashMap<>();
		reached.put("0", List.of()); // no button pushes count too but does not add to sum
		buttonPermutations(buttons, new ArrayList<>(), "0", reached, maxButtons, newStateCond);
		return reached;
	}

	static void buttonPermutations(
		List<Button> buttons,
		List<Button> cur,
		String state,
		Map<String, List<Button>> reached,
		int maxDepth,
		BiPredicate<String, Map<String, List<Button>>> newStateCond
	) {
		if (!reached.containsKey(state)) {
			reached.put(state, List.copyOf(cur));
		}
		if (cur.size() == maxDepth) {
			return;
		}
		for (Button button : buttons) {
			String newState = button.apply(state);
			if (!newStateCond.test(newState, reached)) {
				continue;
			}
			cur.add(button);
			buttonPermutations(buttons, cur, newState, reached, maxDepth, newStateCond);
			cur.removeLast();
		}
	}
}
