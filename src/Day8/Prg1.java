package Day8;


import java.io.FileReader;
import java.io.FileWriter;
import java.util.Properties;

public class Prg1 {

	
	public String FilePath = "./src/Day8/user.properties";
	public Properties properties = new Properties();
	
	public void LoadProperty() 
	{
		try 
		{
			FileReader f = new FileReader(FilePath);			
			properties.load(f);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public void SaveProperty()
	{
		try 
		{
			FileWriter f = new FileWriter(FilePath);
			properties.store(f, "Updated the property");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	
	public void PrintProperty() {
		
		LoadProperty();
		
		for (String key : properties.stringPropertyNames()) {
	        System.out.println(key + " = " + properties.getProperty(key));
	    }
	}
	
	public void AddProperty(String key, String value)
	{
		LoadProperty();
		
		properties.setProperty(key, value);
		
		SaveProperty();
	}

	public void RemoveProperty(String key)
	{
		LoadProperty();
		
		properties.remove(key);
		
		SaveProperty();

	}

	public void ReplaceProperty(String key, String value)
	{
		LoadProperty();
		
		properties.replace(key, value);
		
		SaveProperty();

	}

	public static void main(String[] args) {
		
		Prg1 p1 = new Prg1();
		
		p1.AddProperty("PhoneNo", "123-123-1234");
		System.out.println("After adding phoneNo property");
		p1.PrintProperty();
		
		p1.RemoveProperty("useremail");
		System.out.println("\nAfter removing email property");
		p1.PrintProperty();
		
	}

}
