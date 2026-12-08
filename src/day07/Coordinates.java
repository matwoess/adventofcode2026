package day07;

import org.jspecify.annotations.NonNull;

public record Coordinates(int a, int b) {
	static Coordinates of(String pointCoords) {
		String[] coords = pointCoords.split(",", 2);
		return new Coordinates(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]));
	}

	public Coordinates plus(Coordinates offset) {
		return new Coordinates(this.a + offset.a(), this.b + offset.b());
	}

	public Coordinates halfwayTo(Coordinates other) {
		return new Coordinates((this.a + other.a()) / 2, (this.b + other.b()) / 2);
	}

	@Override
	@NonNull
	public String toString() {
		return a + "," + b;
	}
}
