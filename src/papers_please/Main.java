package papers_please;

import java.util.Scanner;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {

		Person[] people = new Person[10];
		House house = new House();
		FileHandling fileHandling = new FileHandling();
		boolean[] legal = new boolean[10];
		int day = 1;
		int money = 0;
		String date = "23/11/1982";
		int random_value = 0;
		int type = 0;
		int wrong_document = 0;
		boolean allow;
		int income = 20;

		Scanner scanner = new Scanner(System.in);

		
		
		for(int i = 0; i < 10; i++) {
			
			random_value = (int)(Math.random() * 104);
			people[i] = new Person();
			type = (int)(Math.random() * 9) + 1;
			wrong_document = (int)(Math.random() * 1) + 1;

			if(type < 7 || type == 10) {

				people[i].createNID(fileHandling.NIDFile_split[random_value][0], fileHandling.NIDFile_split[random_value][1], fileHandling.NIDFile_split[random_value][2], fileHandling.NIDFile_split[random_value][3], fileHandling.NIDFile_split[random_value][4], fileHandling.NIDFile_split[random_value][5]);
				people[i].createEntryPermit(fileHandling.EntryPermitFile_split[random_value][0], fileHandling.EntryPermitFile_split[random_value][1], fileHandling.EntryPermitFile_split[random_value][2], fileHandling.EntryPermitFile_split[random_value][3], fileHandling.EntryPermitFile_split[random_value][4], fileHandling.EntryPermitFile_split[random_value][5], fileHandling.EntryPermitFile_split[random_value][6]);
				legal[i] = true;
			}
			else if(type < 10) {
				
				if(wrong_document == 1) {
					
					people[i].createNID(fileHandling.NIDFileWRONG_split[random_value][0], fileHandling.NIDFileWRONG_split[random_value][1], fileHandling.NIDFileWRONG_split[random_value][2], fileHandling.NIDFileWRONG_split[random_value][3], fileHandling.NIDFileWRONG_split[random_value][4], fileHandling.NIDFileWRONG_split[random_value][5]);
					people[i].createEntryPermit(fileHandling.EntryPermitFile_split[random_value][0], fileHandling.EntryPermitFile_split[random_value][1], fileHandling.EntryPermitFile_split[random_value][2], fileHandling.EntryPermitFile_split[random_value][3], fileHandling.EntryPermitFile_split[random_value][4], fileHandling.EntryPermitFile_split[random_value][5], fileHandling.EntryPermitFile_split[random_value][6]);
				}
				else {
					people[i].createNID(fileHandling.NIDFile_split[random_value][0], fileHandling.NIDFile_split[random_value][1], fileHandling.NIDFile_split[random_value][2], fileHandling.NIDFile_split[random_value][3], fileHandling.NIDFile_split[random_value][4], fileHandling.NIDFile_split[random_value][5]);
					people[i].createEntryPermit(fileHandling.EntryPermitFileWRONG_split[random_value][0], fileHandling.EntryPermitFileWRONG_split[random_value][1], fileHandling.EntryPermitFileWRONG_split[random_value][2], fileHandling.EntryPermitFileWRONG_split[random_value][3], fileHandling.EntryPermitFileWRONG_split[random_value][4], fileHandling.EntryPermitFileWRONG_split[random_value][5], fileHandling.EntryPermitFileWRONG_split[random_value][6]);
				}
				
				legal[i] = false;
			}
		}
		
		for(int i = 0; i < 10; i++) {
			
			System.out.println("---NID---\nName: " + people[i].nid.name + "\nBirthdate: " + people[i].nid.birthdate + "\nSex: " + people[i].nid.sex + "\nState: " + people[i].nid.state + "\nExpire Date: " + people[i].nid.expire_date + "\nID: " + people[i].nid.id + "\n");
			System.out.println("---Entry Permit---\nName: " + people[i].entry_permit.name + "\nBirthdate: " + people[i].entry_permit.birthdate + "\nPurpose: " + people[i].entry_permit.purpose + "\nDuration: " + people[i].entry_permit.duration + "\nExpire date: " + people[i].entry_permit.expire_date + "\nSeal: " + people[i].entry_permit.seal + "\nID: " + people[i].entry_permit.id + "\n");
			System.out.print("\nAllow? (true/false) ");
			
			allow = scanner.nextBoolean();
			
			if(allow == legal[i]) {
				
				income += 10;
				System.out.println("\n\n+10 (" + income + "$)\n\n");
			}
			else {
				
				income -= 20;
				System.out.println("\n\n-20 (" + income + "$)\n\n");
			}	
		}
		
		System.out.println("Income of the day: " + income + "$");
	}
}
