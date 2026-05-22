package psudo.com;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileOperations {

	public static void main(String[] args) throws IOException {
		File fs = new File("./sample.txt");
		FileInputStream fis = new FileInputStream(fs);
		int asci;
		while((asci = fis.read())!= -1) {
			System.out.print((char)asci);
		}
		long lineCount = Files.lines(Paths.get(fs.getPath())).count();
		System.err.println();
		System.err.println(lineCount);
	}

}
