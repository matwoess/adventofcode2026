package day08;

import day.Day;

public class Day08 implements Day<PasswordSpec, String> {
	void main() {
		run("day08.txt");
	}

	@Override
	public PasswordSpec parseInput(String input) {
		String[] lines = input.split("\\R", 3);
		String seed = lines[0].substring("Seed: ".length());
		int start = Integer.parseInt(lines[1].substring("Password start: ".length()));
		int length = Integer.parseInt(lines[2].substring("Password length: ".length()));
		return new PasswordSpec(seed, start, length);
	}

	@Override
	public String part1(PasswordSpec passwordSpec) {
		String passwordString = generate(passwordSpec);
		return passwordString.substring(passwordSpec.start() - 1, passwordSpec.start() - 1 + passwordSpec.length());
	}

	public String part2(PasswordSpec passwordSpec) {
		return "";
	}

	private String generate(PasswordSpec spec) {
		StringBuilder sb = new StringBuilder();
		sb.append(spec.seed());
		for (int n = 1; sb.length() < spec.start() + spec.length(); n++) {
			String seq = sb.substring(n - 1, n - 1 + n);
			sb.append(reverseString(seq));
		}
		return sb.toString();
	}

	private String reverseString(String seq) {
		return new StringBuilder(seq).reverse().toString();
	}
}
