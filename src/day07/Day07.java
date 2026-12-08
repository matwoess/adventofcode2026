package day07;

import day.Day;

import java.util.List;

public class Day07 implements Day<List<Location>, String> {
	void main() {
		run("day07.txt");
	}

	@Override
	public List<Location> parseInput(String input) {
		return input.lines().map(Location::of).toList();
	}

	@Override
	public String part1(List<Location> locations) {
		Location shovel = locations.stream()
				.filter(location -> location.name().equals("SHOVEL"))
				.findFirst()
				.get();
		Coordinates shovelCoords = shovel.resolve(locations);
		return shovelCoords.toString();
	}

	public String part2(List<Location> locations) {
		int sum = 0;
		return String.valueOf(sum);
	}
}
