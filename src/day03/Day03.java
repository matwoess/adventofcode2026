package day03;

import day.Day;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.IO.println;

public class Day03 implements Day<String[][], Integer> {
	void main() throws IOException {
		var data = parseInput(Files.readString(Path.of("inputs/day03.txt")));
		var answer1 = part1(data);
		println("Answer 1: " + answer1); // 398
		var answer2 = part2(data);
		println("Answer 2: " + answer2); // 2076
	}

	@Override
	public String[][] parseInput(String input) {
		return input.lines()
			.map(line -> line.split(""))
			.toArray(String[][]::new);
	}

	@Override
	public Integer part1(String[][] data) {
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

	@Override
	public Integer part2(String[][] data) {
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

	private int findRotatedSquares(String[][] data, int fromR, int fromC) {
		int nSquares = 0;
		var tl = new Vec2(fromR, fromC);
		for (int r = fromR + 1; r < data.length; r++) {
			for (int c = 0; c <= fromC; c++) {
				if ("#".equals(data[r][c])) {
					var bl = new Vec2(r, c);
					var dist = bl.minus(tl);
					var tr = tl.plus(dist.rot90());
					var br = tr.plus(dist);
					if (!tr.inBounds(data) || !br.inBounds(data)) continue;
					if ("#".equals(data[tr.x()][tr.y()]) && "#".equals(data[br.x()][br.y()])) {
						nSquares++;
					}
				}
			}
		}
		return nSquares;
	}
}
