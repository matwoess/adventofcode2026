package day07;

import day.Day;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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
		Location.Relative relToX = locations.stream()
				.filter(location -> location instanceof Location.Relative rel && rel.other().equals("X"))
				.map(location -> (Location.Relative) location)
				.findFirst()
				.get();
		Coordinates barrelOfQuantumUncertaintyCoords = relToX.resolve(locations).plus(relToX.offset());
		return barrelOfQuantumUncertaintyCoords.toString();
	}
}
