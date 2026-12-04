package papers_please;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileHandling extends Main{

	byte line_number = 0;
	
	String[][] NIDFile_split = new String[104][6];
	String[][] EntryPermitFile_split = new String[104][6];
	String[][] NIDFileWRONG_split = new String[104][6];
	String[][] EntryPermitFileWRONG_split = new String[104][6];
	
	public FileHandling() {
	
		File NIDFile = new File("NIDFile.txt");
		File EntryPermitFile = new File("EntryPermitFile.txt");
		File NIDFileWRONG = new File("NIDFileWRONG.txt");
		File EntryPermitFileWRONG = new File("EntryPermitFileWRONG.txt");
	
		Scanner scanner_NID = null;
		Scanner scanner_EntryPermit = null;
		Scanner scanner_NIDWRONG = null;
		Scanner scanner_EntryPermitWRONG = null;
		
		try {
			
			scanner_NID = new Scanner(NIDFile);
			scanner_EntryPermit = new Scanner(EntryPermitFile);
			scanner_NIDWRONG = new Scanner(NIDFileWRONG);
			scanner_EntryPermitWRONG = new Scanner(EntryPermitFileWRONG);
		} catch (FileNotFoundException e) {

			e.printStackTrace();
		}
	
		while(scanner_NID.hasNextLine()) {
		
			NIDFile_split[line_number] = scanner_NID.nextLine().split(",");
			EntryPermitFile_split[line_number] = scanner_EntryPermit.nextLine().split(",");
			NIDFileWRONG_split[line_number] = scanner_NIDWRONG.nextLine().split(",");
			EntryPermitFileWRONG_split[line_number] = scanner_EntryPermitWRONG.nextLine().split(",");
		
			line_number++;
		}
	}
}