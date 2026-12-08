package day05;

import day.Day;

import java.util.*;
import java.util.function.Predicate;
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
		Map<String, List<Button>> reached = getReachableStates(buttons, 3, _ -> true);
		return reached.keySet().stream().mapToInt(Integer::parseInt).sum();
	}

	public Integer part2(List<Button> buttons) {
		Map<String, List<Button>> reached = getReachableStates(buttons, Integer.MAX_VALUE, s -> s.length() <= 4);
		return reached.keySet().stream().mapToInt(Integer::parseInt).sum();
	}

	static Map<String, List<Button>> getReachableStates(
			List<Button> buttons, int maxButtons, Predicate<String> newStateCond) {
		Map<String, List<Button>> visited = new HashMap<>();
		Queue<String> queue = new ArrayDeque<>();
		visited.put("0", List.of());
		queue.add("0");

		while (!queue.isEmpty()) {
			String state = queue.poll();
			List<Button> path = visited.get(state);
			if (path.size() == maxButtons) {
				continue;
			}
			for (Button button : buttons) {
				String newState = button.apply(state);
				if (visited.containsKey(newState) || !newStateCond.test(newState)) {
					continue;
				}
				List<Button> nextPath = new ArrayList<>(path);
				nextPath.add(button);
				visited.put(newState, nextPath);
				queue.add(newState);
			}
		}
		return visited;
	}
}
