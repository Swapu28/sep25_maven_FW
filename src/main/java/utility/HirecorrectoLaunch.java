package utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class HirecorrectoLaunch {
Properties prop;
	
	public void PropOperations(String filepath) {
	File file= new File(filepath);
	FileInputStream inputStream = new FileInputStream(file);
	
	prop new Properties();
	prop.load(inputStream);
	}

	public String getValue(String key) {
		return prop.getProperty(key);
	}	
	public static void main(String[] args) {
		PropOperations propOperations = new PropOperations(".src//test/resources/hirecorrectologin.properties");
		String value = propOperations.getValue("url");
		System.out.println(value);
		String email = propOperations.getValue("email");
		System.out.println(email);
		String password = propOperations.getValue("password");
		String titel = propOperations.getValue("title");
	}	
}

