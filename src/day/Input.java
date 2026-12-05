package day;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Input {
	static Path INPUTS_FOLDER = Path.of("inputs");

	public static String readInputFile(String inputFileName) {
		try {
			return Files.readString(INPUTS_FOLDER.resolve(inputFileName));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
