package day03;

record Vec2(int x, int y) {

	Vec2 plus(Vec2 other) {
		return new Vec2(this.x + other.x, this.y + other.y);
	}

	Vec2 minus(Vec2 other) {
		return new Vec2(this.x - other.x, this.y - other.y);
	}

	Vec2 rot90() {
		return new Vec2(-this.y, +this.x);
	}

	boolean inBounds(String[][] data) {
		return x >= 0 && x < data.length
			&& y >= 0 && y < data[0].length;
	}
}
