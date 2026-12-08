package day07;

import java.util.List;

public sealed interface Location {
	Location EMPTY_LOC = new Location.Absolute("UNKNOWN", new Coordinates(Integer.MAX_VALUE, Integer.MAX_VALUE));

	String name();

	Coordinates resolve(List<Location> locations);

	static Location of(String inputString) {
		String[] parts = inputString.split(" is ");
		String name = parts[0];
		String rest = parts[1];
		if (rest.startsWith("at ")) {
			return new Absolute(name, Coordinates.of(rest.substring("at ".length())));
		} else if (rest.startsWith("between ")) {
			String[] others = rest.substring("between ".length()).split(" and ", 2);
			return new Between(name, others[0], others[1]);
		} else if (rest.contains(" from ")) {
			String[] relativeTo = rest.split(" from ", 2);
			String otherLocation = relativeTo[1];
			return new Relative(name, otherLocation, Coordinates.of(relativeTo[0]));
		}
		throw new IllegalArgumentException("Invalid location description: " + inputString);
	}

	record Absolute(String name, Coordinates coordinates) implements Location {
		@Override
		public Coordinates resolve(List<Location> locations) {
			return coordinates;
		}
	}

	record Relative(String name, String other, Coordinates offset) implements Location {
		@Override
		public Coordinates resolve(List<Location> locations) {
			Location other = locations.stream()
					.filter(location -> location.name().equals(other()))
					.findFirst()
					.orElse(EMPTY_LOC);

			return other.resolve(locations).plus(offset);
		}
	}

	record Between(String name, String l1, String l2) implements Location {
		@Override
		public Coordinates resolve(List<Location> locations) {
			Location location1 = locations.stream()
					.filter(location -> location.name().equals(l1))
					.findFirst()
					.orElse(EMPTY_LOC);
			Location location2 = locations.stream()
					.filter(location -> location.name().equals(l2))
					.findFirst()
					.orElse(EMPTY_LOC);
			return location1.resolve(locations).halfwayTo(location2.resolve(locations));
		}
	}
}
