

package Exam;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

public class Prg31 {

	public static void main(String[] args) {

		Path inputFile = Paths.get("./java.txt");
        Path outputFile = Paths.get("./output.txt");

        try {
            // Step 1: Read all lines from the input file into a List        
            List<String> lines = Files.readAllLines(inputFile);

            // Step 2: Reverse the order of elements in the list
            Collections.reverse(lines);

            // Step 3: Write the reversed lines to the output file
            Files.write(outputFile, lines);

            System.out.println("File lines reversed and written to " + outputFile.getFileName());

        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
            e.printStackTrace();
        }
	}

}
