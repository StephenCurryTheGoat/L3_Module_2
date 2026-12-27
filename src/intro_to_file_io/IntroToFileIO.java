package intro_to_file_io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.JFileChooser;

public class IntroToFileIO {
	public static void readFile(String name) {
		try {
			BufferedReader br = new BufferedReader(new FileReader("src/intro_to_file_io/" + name));

			String line = br.readLine();
			while (line != null) {
				System.out.println(line);
				line = br.readLine();
			}

			br.close();
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void readFileFromPath(String name) {
		try {
			BufferedReader br = new BufferedReader(new FileReader(name));

			String line = br.readLine();
			while (line != null) {
				System.out.println(line);
				line = br.readLine();
			}

			br.close();
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void readFileByChar(String name) {
		// Read from a file one character at a time
		try {
			FileReader fr = new FileReader("src/intro_to_file_io/" + name);
			int c = fr.read();
			while (c != -1) {
				System.out.print((char) c);
				c = fr.read();

			}
			fr.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void writeFile(String name, String message) {
		try {
			FileWriter fw = new FileWriter("src/intro_to_file_io/" + name, false);

			/*
			 * NOTE: To append to a file that already exists, add true as a second parameter
			 * when calling the FileWriter constructor. (e.g. FileWriter fw = new
			 * FileWriter("src/intro_to_file_io/test2.txt", true);)
			 */

			fw.write(message);

			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void openWithFileChooser() {
		// Using a file chooser
		JFileChooser jfc = new JFileChooser();
		int returnVal = jfc.showOpenDialog(null);
		if (returnVal == JFileChooser.APPROVE_OPTION) {
			String fileName = jfc.getSelectedFile().getAbsolutePath();
			System.out.println(fileName);
			readFileFromPath(fileName);
		}
	}

	// public static String encrypt(String clearText) {
	// String encrypted = "";
	// for(int i = 0; i < clearText.length(); i++) {
	// encrypted += clearText.charAt(i);
	// }
	// return encrypted;
	// }

	// public static void main(String[] args) {
	// System.out.println(encrypt("zzzz"));
	// }
	public static String encrypt(String clearText) {
		String encrypted = "";
		for (int i = 0; i < clearText.length(); i++) {
			encrypted += (char) (clearText.charAt(i) + 1);
		}
		return encrypted;
	}

	//public static void main(String[] args) {
		//System.out.println(encrypt("Man united is good"));
		//System.out.println(decrypt("clearText"));
	//}

	public static String decrypt(String encrypted) {
		String clearText = "";
		for (int i = 0; i < encrypted.length(); i++) {
			clearText += (char) (encrypted.charAt(i) - 1);
		}
		return clearText;
	}

	static final String NOTICE = "/Copyright (c) 2026 by Aqeel";

	public static void main(String[] args) throws IOException {
		JFileChooser chooser = new JFileChooser();
		chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION)
			return;

		File folder = chooser.getSelectedFile();

		try (Stream<Path> paths = Files.walk(folder.toPath())) {
			for (Path p : paths.collect(Collectors.toList())) {
				if (Files.isRegularFile(p) && p.toString().endsWith(".java")) {
					addNotice(p);

				}
			}
		}
	}
static void addNotice(Path file) throws IOException {
	String text = new String(Files.readAllBytes(file), StandardCharsets.ISO_8859_1);
		if(text.startsWith(NOTICE)) return;
		
		String updated = NOTICE + System.lineSeparator() + text;
		Files.write(file, updated.getBytes(StandardCharsets.ISO_8859_1));
		System.out.println("Updated " + file);
}
}
