package Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
	private File file;
	
	public FileHandler(String filename) {
		this.file=new File(filename);
		try {
			if(!file.exists()) {
				file.createNewFile();
			}
		}catch(IOException e) {
			System.out.println("Error creating CSV file: "+e.getMessage());
			
		}
	}
	public List<Contacts> loadContacts(){
		List<Contacts> contacts= new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    contacts.add(new Contacts(data[0], data[1], data[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading CSV file: " + e.getMessage());
        }
        return contacts;
	}
	public void saveContacts(List<Contacts> contacts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Contacts c : contacts) {
                bw.write(c.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing CSV file: " + e.getMessage());
        }
    }
}
