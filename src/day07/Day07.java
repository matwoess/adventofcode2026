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
		Map<Location, Coordinates> resolved = locations.stream()
				.collect(Collectors.toMap(Function.identity(), location -> location.resolve(locations)));
		Location.Absolute X = findBigX(locations, resolved);
		Location.Absolute barrelOfQuantumUncertainty = X;
		Coordinates coords = barrelOfQuantumUncertainty.resolve(locations);
		return coords.toString();
	}

	private Location.Absolute findBigX(List<Location> locations, Map<Location, Coordinates> resolved) {
		for (Location l1 : locations) {
			for (Location l2 : locations) {
				if (l2.equals(l1)) continue;
				for (Location r1 : locations) {
					for (Location r2 : locations) {
						if (r2.equals(r1)) continue;
						Coordinates coords1 = resolved.get(l1).halfwayTo(resolved.get(l2));
						Coordinates coords2 = resolved.get(r1).halfwayTo(resolved.get(r2));
						if (coords1.equals(coords2)) {
							return new Location.Absolute("X", coords1);
						}
					}
				}
			}
		}
		return null;
	}
}
