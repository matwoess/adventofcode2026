package day05;

import org.jspecify.annotations.NonNull;

public sealed interface Button {

	String apply(String display);

	static Button of(String description) {
		assert description.startsWith("[") && description.endsWith("]")
			: "Button description is not in brackets: " + description;
		String croppedDescription = description.substring(1, description.length() - 1);
		return switch (croppedDescription) {
			case "oct" -> new Octal();
			case "bksp" -> new Backspace();
			case String desc -> {
				if ('/' == desc.charAt(0)) {
					yield new Divide(Integer.parseInt(desc.substring(1)));
				} else if ('*' == desc.charAt(0)) {
					yield new Multiply(Integer.parseInt(desc.substring(1)));
				} else {
					if (desc.contains("->")) {
						String[] values = desc.split("->");
						yield new Replace(values[0], values[1]);
					} else {
						yield new Append(desc);
					}
				}
			}
		};
	}

	record Append(String number) implements Button {
		@Override
		public String apply(String display) {
			if (display.equals("0")) {
				return number;
			}
			return display + number;
		}

		@Override
		@NonNull
		public String toString() {
			return "[%s]".formatted(number);
		}
	}

	record Multiply(int factor) implements Button {
		@Override
		public String apply(String display) {
			return String.valueOf(Integer.parseInt(display) * factor);
		}

		@Override
		@NonNull
		public String toString() {
			return "[*%d]".formatted(factor);
		}
	}

	record Divide(int factor) implements Button {
		@Override
		public String apply(String display) {
			return String.valueOf(Integer.parseInt(display) / factor);
		}

		@Override
		@NonNull
		public String toString() {
			return "[/%d]".formatted(factor);
		}
	}

	record Replace(String toReplace, String replacement) implements Button {
		@Override
		public String apply(String display) {
			return display.replace(toReplace, replacement);
		}

		@Override
		@NonNull
		public String toString() {
			return "[%s->%s]".formatted(toReplace, replacement);
		}
	}

	record Octal() implements Button {
		@Override
		public String apply(String display) {
			return Integer.toOctalString(Integer.parseInt(display));
		}

		@Override
		@NonNull
		public String toString() {
			return "[oct]";
		}
	}

	record Backspace() implements Button {
		@Override
		public String apply(String display) {
			if (display.length() == 1) return "0";
			return display.substring(0, display.length() - 1);
		}

		@Override
		@NonNull
		public String toString() {
			return "[bksp]";
		}
	}
}
