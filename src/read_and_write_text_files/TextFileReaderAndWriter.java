package read_and_write_text_files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class TextFileReaderAndWriter {

	public static void main(String[] args) {
		String inputPath = "src/read_and_write_text_files/input.txt";
		String outputPath = "src/read_and_write_text_files/output.txt";

		System.out.println("My program is running from: " + Paths.get("").toAbsolutePath());

		try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
				BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter text you want to write => ");
			String userInput = sc.nextLine();

			// पहले user input को लिखो
			writer.write(userInput);
			writer.newLine();

			// फिर input.txt से data पढ़कर लिखो
			String line;
			while ((line = reader.readLine()) != null) {
				writer.write(line.toUpperCase());
				writer.newLine();
			}

			System.out.println("Data processed and written to output.txt");
			sc.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
