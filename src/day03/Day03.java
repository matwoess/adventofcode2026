package day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static java.lang.IO.println;

public class Day03 {
	void main() throws IOException {
		var input = readInput(Path.of("inputs/day03.txt"));
		var data = preProcessData(input);
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // 398
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // 2076
	}

	static String readInput(Path inputFile) throws IOException {
		return Files.readString(inputFile);
	}

	private int part1(String[][] data) {
		int nSquares = 0;
		for (int r = 0; r < data.length; r++) {
			for (int c = 0; c < data[r].length; c++) {
				if ("#".equals(data[r][c])) {
					nSquares += findSquares(data, r, c);
				}
			}
		}
		return nSquares;
	}

	private int findSquares(String[][] data, int fromR, int fromC) {
		int nSquares = 0;
		for (int r = fromR + 1; r < data.length; r++) {
			int squareLen = r - fromR;
			if (fromC + squareLen >= data[0].length) break;
			if ("#".equals(data[r][fromC])) {
				if ("#".equals(data[fromR][fromC + squareLen]) && "#".equals(data[r][fromC + squareLen])) {
					nSquares++;
				}
			}
		}
		return nSquares;
	}

	private int part2(String[][] data) {
		int nSquares = 0;
		for (int r = 0; r < data.length; r++) {
			for (int c = 0; c < data[r].length; c++) {
				if ("#".equals(data[r][c])) {
					nSquares += findRotatedSquares(data, r, c);
				}
			}
		}
		return nSquares;
	}

	record Vec2(int x, int y) {
		Vec2 plus(Vec2 other) {
			return new Vec2(this.x + other.x, this.y + other.y);
		}

		Vec2 minus(Vec2 other) {
			return new Vec2(this.x - other.x, this.y - other.y);
		}

		boolean inBounds(String[][] data) {
			return x >= 0 && x < data.length
				&& y >= 0 && y < data[0].length;
		}
	}

	private int findRotatedSquares(String[][] data, int fromR, int fromC) {
		int nSquares = 0;
		var tl = new Vec2(fromR, fromC);
		for (int r = fromR + 1; r < data.length; r++) {
			for (int c = 0; c <= fromC; c++) {
				if ("#".equals(data[r][c])) {
					var bl = new Vec2(r, c);
					var dist = bl.minus(tl);
					var tr = tl.plus(new Vec2(-dist.y, dist.x));
					var br = tr.plus(dist);
					if (!tr.inBounds(data) || !br.inBounds(data)) continue;
					if ("#".equals(data[tr.x][tr.y]) && "#".equals(data[br.x][br.y])) {
						printSquare(tl,tr,bl,br);
						nSquares++;
					}
				}
			}
		}
		return nSquares;
	}

	private void printSquare(Vec2 tl, Vec2 tr, Vec2 bl, Vec2 br) {
		println("%s, %s, %s, %s".formatted(tl, tr, bl, br));
	}

	private String[][] preProcessData(String input) {
		return Stream.of(input.split("\n"))
			.map(line -> line.split(""))
			.toArray(String[][]::new);
	}
}
