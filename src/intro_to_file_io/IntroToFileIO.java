package intro_to_file_io;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JFileChooser;

public class IntroToFileIO {
	public static void readFile(String name) {
		try {
			BufferedReader br = new BufferedReader(new FileReader("src/intro_to_file_io/"+name));
			
			String line = br.readLine();
			while(line != null){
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
			while(line != null){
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
		//Read from a file one character at a time
				try {
					FileReader fr = new FileReader("src/intro_to_file_io/"+name);
					int c = fr.read();
					while(c != -1){
						System.out.print((char)c);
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
			FileWriter fw = new FileWriter("src/intro_to_file_io/"+name, false);
			
			/*
			NOTE: To append to a file that already exists, add true as a second parameter when calling the
			      FileWriter constructor.
			      (e.g. FileWriter fw = new FileWriter("src/intro_to_file_io/test2.txt", true);)
			*/
			
			fw.write(message);
				
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}
	
	public static void openWithFileChooser() {
		//Using a file chooser
				JFileChooser jfc = new JFileChooser();
				int returnVal = jfc.showOpenDialog(null);
				if (returnVal == JFileChooser.APPROVE_OPTION) {
					String fileName = jfc.getSelectedFile().getAbsolutePath();
					System.out.println(fileName);
					readFileFromPath(fileName);
				}
	}
	
	public static String encrypt(String clearText) {
		String encrypted = "";
		for(int i = 0; i < clearText.length(); i++) {
			encrypted += clearText.charAt(i);
		}
		return encrypted;
	}
	
	public static void main(String[] args) {
		System.out.println(encrypt("zzzz"));
	}
}
