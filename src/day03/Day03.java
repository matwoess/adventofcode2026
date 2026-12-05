package day03;

import day.Day;

public class Day03 implements Day<String[][], Integer> {
	void main() {
		run("inputs/day03.txt");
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
